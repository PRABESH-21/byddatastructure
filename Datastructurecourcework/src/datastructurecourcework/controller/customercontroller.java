package datastructurecourcework.controller;

import datastructurecourcework.model.customermodel;
import datastructurecourcework.model.Vehicle;
import datastructurecourcework.model.TestDriveBooking;
import datastructurecourcework.model.NotificationManager; 
import datastructurecourcework.model.SalesManager; 
import datastructurecourcework.model.Sale;         
import datastructurecourcework.view.customer;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Queue; 

public class customercontroller {
    private customer view;
    private customermodel model;
    private String currentCustomer;
    
    public customercontroller(customer view) {
        this.view = view;
        this.model = new customermodel();
        this.currentCustomer = "Customer"; // Default customer name
    }
    
    public void loadInitialData() {
        // Load test drive bookings for current customer
        ArrayList<TestDriveBooking> bookings = model.getCustomerBookings(currentCustomer);
        view.updateTestDriveTable(bookings);
    }
    
    //  TEST DRIVE METHODS 
    
    public void bookTestDrive(String carModel) {
        JDialog dialog = new JDialog((Frame) null, "Book Test Drive", true);
        dialog.setLayout(new GridLayout(5, 2, 10, 10));
        
        JLabel nameLabel = new JLabel("Full Name:");
        JTextField nameField = new JTextField(currentCustomer);
        
        JLabel idLabel = new JLabel("ID Number:");
        JTextField idField = new JTextField();
        
        JLabel timeLabel = new JLabel("Time Slot:");
        String[] timeSlots = {"10:00 AM", "11:00 AM", "12:00 PM", "2:00 PM", "3:00 PM", "4:00 PM"};
        JComboBox<String> timeCombo = new JComboBox<>(timeSlots);
        
        JLabel modelLabel = new JLabel("Car Model:");
        JTextField modelField = new JTextField(carModel);
        modelField.setEditable(false);
        
        JButton bookBtn = new JButton("Book Now");
        JButton cancelBtn = new JButton("Cancel");
        
        dialog.add(nameLabel); dialog.add(nameField);
        dialog.add(idLabel); dialog.add(idField);
        dialog.add(timeLabel); dialog.add(timeCombo);
        dialog.add(modelLabel); dialog.add(modelField);
        dialog.add(bookBtn); dialog.add(cancelBtn);
        
        bookBtn.addActionListener(e -> {
            String customerName = nameField.getText().trim();
            String idNumber = idField.getText().trim();
            String timeSlot = (String) timeCombo.getSelectedItem();
            
            if (customerName.isEmpty() || idNumber.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Please fill all required fields!");
                return;
            }
            
            // Generate booking ID
            String bookingId = "TD" + (model.getAllTestDriveBookings().size() + 1001);
            
            TestDriveBooking booking = new TestDriveBooking(
                bookingId, 
                customerName, 
                timeSlot, 
                carModel, 
                "Pending"
            );
            
           // In the bookTestDrive method, after successful booking:
if (model.bookTestDrive(booking)) {
    JOptionPane.showMessageDialog(dialog, 
        "Test drive booked successfully!\n\n" +
        "Booking ID: " + bookingId + "\n" +
        "Car Model: " + carModel + "\n" +
        "Time Slot: " + timeSlot + "\n" +
        "Status: Pending\n\n" +
        "Please bring your valid ID to our showroom."
    );
    
    //  Send notification to admin
    NotificationManager.getInstance().addActivity(
        "Customer " + customerName + " booked test drive for " + carModel + 
        " at " + timeSlot
    );
    
    dialog.dispose();
    loadInitialData();
}else {
                JOptionPane.showMessageDialog(dialog, 
                    "Failed to book test drive!\n" +
                    "This time slot might already be taken for " + carModel + ".\n" +
                    "Please try a different time slot."
                );
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(view);
        dialog.setVisible(true);
    }
    
    public void cancelTestDrive() {
        String bookingId = view.getSelectedTestDriveId();
        if (bookingId == null) {
            view.showMessage("Please select a test drive booking to cancel!");
            return;
        }
        
        // Get booking details
        String bookingDetails = getBookingDetails(bookingId);
        
        int confirm = JOptionPane.showConfirmDialog(
            view,
            "Are you sure you want to cancel this test drive booking?\n\n" +
            bookingDetails + "\n\n" +
            "This action cannot be undone!",
            "Confirm Cancel",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (model.cancelTestDrive(bookingId)) {
                view.showMessage("Test drive booking cancelled successfully!");
                loadInitialData(); // Refresh the table
            } else {
                view.showMessage("Failed to cancel test drive booking!");
            }
        }
    }
    
    private String getBookingDetails(String bookingId) {
        for (TestDriveBooking booking : model.getAllTestDriveBookings()) {
            if (booking.getId().equals(bookingId)) {
                return "Booking ID: " + booking.getId() + "\n" +
                       "Car Model: " + booking.getCarModel() + "\n" +
                       "Time Slot: " + booking.getTimeSlot() + "\n" +
                       "Status: " + booking.getStatus();
            }
        }
        return "Booking not found";
    }
    
    //  VEHICLE PURCHASE METHODS 
    
public void buyVehicle(String carModel) {
    // Check if vehicle is available
    Vehicle vehicle = model.getVehicleByModel(carModel);
    if (vehicle == null) {
        view.showMessage("Sorry, " + carModel + " is not available for purchase!");
        return;
    }
    
    // Create purchase form dialog
    JDialog dialog = new JDialog((Frame) null, "Purchase Vehicle - " + carModel, true);
    dialog.setSize(500, 450);
    dialog.setLayout(new BorderLayout(10, 10));
    
    // Main panel with BoxLayout
    JPanel mainPanel = new JPanel();
    mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
    mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
    
    // Form fields
    JTextField nameField = new JTextField(currentCustomer);
    JTextField idField = new JTextField();
    JTextField phoneField = new JTextField();
    JTextField addressField = new JTextField();
    String[] paymentMethods = {"Cash", "Bank Transfer", "Finance/Loan"};
    JComboBox<String> paymentCombo = new JComboBox<>(paymentMethods);
    JTextField modelField = new JTextField(carModel);
    modelField.setEditable(false);
    JTextField priceField = new JTextField(String.format("%,.2f", vehicle.getPrice()));
    priceField.setEditable(false);
    
    // Set preferred height for all components
    Dimension fieldSize = new Dimension(400, 30);
    nameField.setMaximumSize(fieldSize);
    idField.setMaximumSize(fieldSize);
    phoneField.setMaximumSize(fieldSize);
    addressField.setMaximumSize(fieldSize);
    paymentCombo.setMaximumSize(fieldSize);
    modelField.setMaximumSize(fieldSize);
    priceField.setMaximumSize(fieldSize);
    
    // Add components with labels
    mainPanel.add(new JLabel("Full Name:"));
    mainPanel.add(Box.createVerticalStrut(5));
    mainPanel.add(nameField);
    mainPanel.add(Box.createVerticalStrut(10));
    
    mainPanel.add(new JLabel("ID Number:"));
    mainPanel.add(Box.createVerticalStrut(5));
    mainPanel.add(idField);
    mainPanel.add(Box.createVerticalStrut(10));
    
    mainPanel.add(new JLabel("Phone Number:"));
    mainPanel.add(Box.createVerticalStrut(5));
    mainPanel.add(phoneField);
    mainPanel.add(Box.createVerticalStrut(10));
    
    mainPanel.add(new JLabel("Address:"));
    mainPanel.add(Box.createVerticalStrut(5));
    mainPanel.add(addressField);
    mainPanel.add(Box.createVerticalStrut(10));
    
    mainPanel.add(new JLabel("Payment Method:"));
    mainPanel.add(Box.createVerticalStrut(5));
    mainPanel.add(paymentCombo);
    mainPanel.add(Box.createVerticalStrut(15));
    
    mainPanel.add(new JSeparator());
    mainPanel.add(Box.createVerticalStrut(10));
    
    mainPanel.add(new JLabel("Car Model:"));
    mainPanel.add(Box.createVerticalStrut(5));
    mainPanel.add(modelField);
    mainPanel.add(Box.createVerticalStrut(10));
    
    mainPanel.add(new JLabel("Price (NPR):"));
    mainPanel.add(Box.createVerticalStrut(5));
    mainPanel.add(priceField);
    
    // Button panel at bottom
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
    JButton confirmBtn = new JButton("Confirm Purchase");
    JButton cancelBtn = new JButton("Cancel");
    
    confirmBtn.setPreferredSize(new Dimension(150, 35));
    cancelBtn.setPreferredSize(new Dimension(150, 35));
    
    buttonPanel.add(confirmBtn);
    buttonPanel.add(cancelBtn);
    
    // Add panels to dialog
    dialog.add(mainPanel, BorderLayout.CENTER);
    dialog.add(buttonPanel, BorderLayout.SOUTH);
    
    // Confirm button action
    confirmBtn.addActionListener(e -> {
        String customerName = nameField.getText().trim();
        String idNumber = idField.getText().trim();
        String phone = phoneField.getText().trim();
        String address = addressField.getText().trim();
        String paymentMethod = (String) paymentCombo.getSelectedItem();
        
        if (customerName.isEmpty() || idNumber.isEmpty() || phone.isEmpty() || address.isEmpty()) {
            JOptionPane.showMessageDialog(dialog, 
                "Please fill in all required fields!", 
                "Incomplete Information", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(
            dialog,
            "Confirm Purchase:\n\n" +
            "Customer: " + customerName + "\n" +
            "Car Model: " + carModel + "\n" +
            "Price: NPR " + String.format("%,.2f", vehicle.getPrice()) + "\n" +
            "Payment: " + paymentMethod + "\n\n" +
            "Proceed with purchase?",
            "Confirm Purchase",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            //  Update vehicle stock
            if (model.purchaseVehicle(carModel)) {
                
                //  Create and add sale record to SalesManager
                String saleId = SalesManager.getInstance().generateSaleId();
                Sale newSale = new Sale(
                    saleId,
                    carModel,
                    customerName,
                    vehicle.getPrice(),
                    "Complete"  // Mark as Complete since payment is made
                );
                
                // Add the sale to the shared SalesManager
                SalesManager.getInstance().addSale(newSale);
                
                //  Add notification for admin
                NotificationManager.getInstance().addActivity(
                    "Customer " + customerName + " purchased " + carModel + 
                    " for NPR " + String.format("%,.2f", vehicle.getPrice())
                );
                
                // Show success message
                JOptionPane.showMessageDialog(
                    dialog,
                    "✅ PURCHASE SUCCESSFUL! ✅\n\n" +
                    "Sale ID: " + saleId + "\n" +
                    "Customer: " + customerName + "\n" +
                    "Car Model: " + carModel + "\n" +
                    "Price: NPR " + String.format("%,.2f", vehicle.getPrice()) + "\n" +
                    "Payment: " + paymentMethod + "\n\n" +
                    "You will receive a confirmation email shortly.\n\n" +
                    "Showroom Address:\n" +
                    "BYD Nepal, Kathmandu\n\n" +
                    "Contact: +977-123-456789\n" +
                    "Email: sales@bydnepal.com\n\n" +
                    "Thank you for choosing BYD!",
                    "Purchase Confirmation",
                    JOptionPane.INFORMATION_MESSAGE
                );
                
                dialog.dispose();
                
            } else {
                JOptionPane.showMessageDialog(dialog, 
                    "Purchase failed!\n" + carModel + " might be out of stock.\n" +
                    "Please contact our sales team.", 
                    "Purchase Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    });
    
    // Cancel button action
    cancelBtn.addActionListener(e -> dialog.dispose());
    
    // Style the dialog
    dialog.setLocationRelativeTo(view);
    dialog.setResizable(false);
    dialog.setVisible(true);
}
    //  SEARCH AND SORT METHODS 
    
    public void searchVehicle(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            view.showMessage("Please enter a search term!");
            return;
        }
        
        searchTerm = searchTerm.trim();
        
        // Try binary search first for exact match
        Vehicle exactMatch = model.searchVehicleBinary(searchTerm);
        if (exactMatch != null) {
            showVehicleDetails(exactMatch);
            return;
        }
        
        // Try linear search for partial matches
        ArrayList<Vehicle> results = model.searchVehicleLinear(searchTerm);
        if (!results.isEmpty()) {
            showSearchResults(results, searchTerm);
        } else {
            view.showMessage("No vehicles found matching: '" + searchTerm + "'\n\n" +
                "Try searching by:\n" +
                "- Model name (e.g., 'ATTO', 'SEAL')\n" +
                "- Vehicle type (e.g., 'SUV', 'Sedan')\n" +
                "- Year (e.g., '2024')"
            );
        }
    }
    
    private void showVehicleDetails(Vehicle vehicle) {
        JOptionPane.showMessageDialog(view,
            " VEHICLE DETAILS \n\n" +
            "Model: " + vehicle.getModel() + "\n" +
            "Type: " + vehicle.getType() + "\n" +
            "Year: " + vehicle.getYear() + "\n" +
            "Price: NPR " + String.format("%,.2f", vehicle.getPrice()) + "\n" +
            "Status: " + vehicle.getStatus() + "\n" +
            "Stock Available: " + vehicle.getStock() + "\n\n" +
            "Contact us for more details!",
            "Vehicle Information",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
    
    private void showSearchResults(ArrayList<Vehicle> results, String searchTerm) {
        StringBuilder message = new StringBuilder();
        message.append("🔍 SEARCH RESULTS for '").append(searchTerm).append("'\n\n");
        message.append("Found ").append(results.size()).append(" vehicle(s):\n\n");
        
        for (int i = 0; i < results.size(); i++) {
            Vehicle v = results.get(i);
            message.append(i + 1).append(". ").append(v.getModel())
                  .append(" (").append(v.getType()).append(")")
                  .append(" - ").append(v.getYear())
                  .append("\n   Price: NPR ").append(String.format("%,.2f", v.getPrice()))
                  .append("\n   Status: ").append(v.getStatus())
                  .append("\n\n");
        }
        
        JOptionPane.showMessageDialog(view, message.toString(), "Search Results", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public void sortByPrice() {
        ArrayList<Vehicle> sorted = model.sortByPrice();
        showSortedResults(sorted, "Price (Low to High)");
    }
    
    public void sortByYear() {
        ArrayList<Vehicle> sorted = model.sortByYear();
        showSortedResults(sorted, "Year (Oldest to Newest)");
    }
    
    private void showSortedResults(ArrayList<Vehicle> sorted, String sortBy) {
        if (sorted.isEmpty()) {
            view.showMessage("No vehicles available to sort!");
            return;
        }
        
        StringBuilder message = new StringBuilder();
        message.append(" VEHICLES SORTED BY ").append(sortBy.toUpperCase()).append("\n\n");
        
        for (int i = 0; i < sorted.size(); i++) {
            Vehicle v = sorted.get(i);
            if (sortBy.contains("Price")) {
                message.append(i + 1).append(". ").append(v.getModel())
                      .append(" - NPR ").append(String.format("%,.2f", v.getPrice()))
                      .append("\n");
            } else {
                message.append(i + 1).append(". ").append(v.getModel())
                      .append(" (").append(v.getYear()).append(")")
                      .append(" - NPR ").append(String.format("%,.2f", v.getPrice()))
                      .append("\n");
            }
        }
        
        JOptionPane.showMessageDialog(view, message.toString(), "Sorted Results", JOptionPane.INFORMATION_MESSAGE);
    }
    
    // LOGOUT METHOD 
    
    public void logout() {
        int confirm = JOptionPane.showConfirmDialog(
            view,
            "Are you sure you want to logout?",
            "Confirm Logout",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            view.dispose();
            
            try {
                datastructurecourcework.view.login loginView = new datastructurecourcework.view.login();
                loginView.setVisible(true);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error loading login screen: " + e.getMessage());
            }
        }
    }
    
    //  GETTERS AND SETTERS 
    
    public void setCurrentCustomer(String customerName) {
        this.currentCustomer = customerName;
        loadInitialData(); // Load bookings for this customer
    }
    
    public String getCurrentCustomer() {
        return currentCustomer;
    }
    
    //  ADDITIONAL FEATURES 
    
    public void showVehicleStatistics() {
        ArrayList<Vehicle> vehicles = model.getAllVehicles();
        int totalVehicles = vehicles.size();
        int availableCount = 0;
        double totalValue = 0;
        
        for (Vehicle v : vehicles) {
            if ("Available".equals(v.getStatus())) {
                availableCount++;
            }
            totalValue += v.getPrice() * v.getStock();
        }
        
        String message = "VEHICLE STATISTICS \n\n" +
                        "Total Models: " + totalVehicles + "\n" +
                        "Available for Purchase: " + availableCount + "\n" +
                        "Total Inventory Value: NPR " + String.format("%,.2f", totalValue) + "\n\n" +
                        "Most Expensive: " + getMostExpensiveVehicle() + "\n" +
                        "Most Affordable: " + getMostAffordableVehicle();
        
        view.showMessage(message);
    }
    
    private String getMostExpensiveVehicle() {
        ArrayList<Vehicle> sortedByPrice = model.sortByPrice();
        if (sortedByPrice.isEmpty()) return "N/A";
        Vehicle mostExpensive = sortedByPrice.get(sortedByPrice.size() - 1);
        return mostExpensive.getModel() + " (NPR " + String.format("%,.2f", mostExpensive.getPrice()) + ")";
    }
    
    private String getMostAffordableVehicle() {
        ArrayList<Vehicle> sortedByPrice = model.sortByPrice();
        if (sortedByPrice.isEmpty()) return "N/A";
        Vehicle mostAffordable = sortedByPrice.get(0);
        return mostAffordable.getModel() + " (NPR " + String.format("%,.2f", mostAffordable.getPrice()) + ")";
    }
}