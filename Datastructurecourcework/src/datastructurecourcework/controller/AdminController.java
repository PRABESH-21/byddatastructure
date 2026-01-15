package datastructurecourcework.controller;

import datastructurecourcework.model.adminModel;
import datastructurecourcework.model.Vehicle;
import datastructurecourcework.model.User;
import datastructurecourcework.model.Sale;
import datastructurecourcework.model.NotificationManager; 
import datastructurecourcework.view.admin;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Queue;

public class AdminController {
    private admin view;
    private adminModel model;
    
    public AdminController(admin view) {
        this.view = view;
        this.model = new adminModel();
    }
    
   public void loadInitialData() {
    loadVehicles();
    loadUsers();
    loadSales();
    updateStatistics();
    loadRecentActivities();  
}


private void loadRecentActivities() {
    // Clear the text area first
    view.getRecentActivitiesTextArea().setText("");
    
    // Get activities from NotificationManager
    Queue<String> activities = NotificationManager.getInstance().getAllActivities();
    
    // Display them in the admin view
    StringBuilder activityText = new StringBuilder();
    for (String activity : activities) {
        activityText.append("• ").append(activity).append("\n");
    }
    
    view.getRecentActivitiesTextArea().setText(activityText.toString());
}
    
    private void loadVehicles() {
        ArrayList<Vehicle> vehicles = model.getAllVehicles();
        view.updateVehicleTable(vehicles);
    }
    
    private void loadUsers() {
        ArrayList<User> users = model.getAllUsers();
        view.updateUserTable(users);
    }
    
    private void loadSales() {
        ArrayList<Sale> sales = model.getAllSales();
        view.updateSalesTable(sales);
    }
    
   private void updateStatistics() {
    int total = model.getTotalVehicles();
    int available = model.getAvailableVehicles();
    int sold = model.getSoldVehicles();
    view.updateStatistics(total, available, sold);
}
    
    
    
    public void addVehicle() {
        JDialog dialog = new JDialog((Frame) null, "Add New Vehicle", true);
         dialog.setLayout(new GridLayout(8, 2, 10, 10));
        
        JLabel idLabel = new JLabel("Vehicle ID:");
        JTextField idField = new JTextField();
        
        JLabel modelLabel = new JLabel("Model:");
        JTextField modelField = new JTextField();
        
        JLabel typeLabel = new JLabel("Type:");
        JTextField typeField = new JTextField();
        
        JLabel yearLabel = new JLabel("Year:");
        JTextField yearField = new JTextField();
        
        JLabel priceLabel = new JLabel("Price:");
        JTextField priceField = new JTextField();
        
        JLabel stockLabel = new JLabel("Stock:");     
    JTextField stockField = new JTextField();
    
        JLabel statusLabel = new JLabel("Status:");
        String[] statuses = {"Available", "Sold", "Maintenance", "Out of Stock"};
        JComboBox<String> statusCombo = new JComboBox<>(statuses);
        
        JButton saveBtn = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");
        
        dialog.add(idLabel); dialog.add(idField);
        dialog.add(modelLabel); dialog.add(modelField);
        dialog.add(typeLabel); dialog.add(typeField);
        dialog.add(yearLabel); dialog.add(yearField);
        dialog.add(priceLabel); dialog.add(priceField);
        dialog.add(stockLabel); dialog.add(stockField); 
        dialog.add(statusLabel); dialog.add(statusCombo);
        dialog.add(saveBtn); dialog.add(cancelBtn);
        
        saveBtn.addActionListener(e -> {
            try {
                String id = idField.getText().trim();
                String modelName = modelField.getText().trim();
                String type = typeField.getText().trim();
                int year = Integer.parseInt(yearField.getText().trim());
                double price = Double.parseDouble(priceField.getText().trim());
                 int stock = Integer.parseInt(stockField.getText().trim());
                String status = (String) statusCombo.getSelectedItem();
                
                if (id.isEmpty() || modelName.isEmpty() || type.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Please fill all required fields!");
                    return;
                }
                
                Vehicle vehicle = new Vehicle(id, modelName, type, year, price, stock, status); 
                if (model.addVehicle(vehicle)) {
                    JOptionPane.showMessageDialog(dialog, "Vehicle added successfully!");
                    dialog.dispose();
                    loadVehicles();
                    updateStatistics();
                    view.addRecentActivity("Added vehicle: " + modelName);
                } else {
                    JOptionPane.showMessageDialog(dialog, "Vehicle ID already exists!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Please enter valid numbers for year and price!");
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        dialog.setSize(400, 350);
        dialog.setLocationRelativeTo(view);
        dialog.setVisible(true);
    }
    
    public void editVehicle() {
        String vehicleId = view.getSelectedVehicleId();
        if (vehicleId == null) {
            view.showMessage("Please select a vehicle to edit!");
            return;
        }
        
        Vehicle vehicleToEdit = null;
        for (Vehicle v : model.getAllVehicles()) {
            if (v.getVehicleId().equals(vehicleId)) {
                vehicleToEdit = v;
                break;
            }
        }
        
        if (vehicleToEdit == null) {
            view.showMessage("Vehicle not found!");
            return;
        }
        
        JDialog dialog = new JDialog((Frame) null, "Edit Vehicle", true);
        dialog.setLayout(new GridLayout(8, 2, 10, 10));
        
        JLabel idLabel = new JLabel("Vehicle ID:");
        JTextField idField = new JTextField(vehicleToEdit.getVehicleId());
        idField.setEditable(false);
        
        JLabel modelLabel = new JLabel("Model:");
        JTextField modelField = new JTextField(vehicleToEdit.getModel());
        
        JLabel typeLabel = new JLabel("Type:");
        JTextField typeField = new JTextField(vehicleToEdit.getType());
        
        JLabel yearLabel = new JLabel("Year:");
        JTextField yearField = new JTextField(String.valueOf(vehicleToEdit.getYear()));
        
        JLabel priceLabel = new JLabel("Price:");
        JTextField priceField = new JTextField(String.valueOf(vehicleToEdit.getPrice()));
        
        JLabel stockLabel = new JLabel("Stock:");     
    JTextField stockField = new JTextField(String.valueOf(vehicleToEdit.getStock()));
        JLabel statusLabel = new JLabel("Status:");
        String[] statuses = {"Available", "Sold", "Maintenance", "Out of Stock"};
        JComboBox<String> statusCombo = new JComboBox<>(statuses);
        statusCombo.setSelectedItem(vehicleToEdit.getStatus());
        
        JButton updateBtn = new JButton("Update");
        JButton cancelBtn = new JButton("Cancel");
        
        dialog.add(idLabel); dialog.add(idField);
        dialog.add(modelLabel); dialog.add(modelField);
        dialog.add(typeLabel); dialog.add(typeField);
        dialog.add(yearLabel); dialog.add(yearField);
        dialog.add(priceLabel); dialog.add(priceField);
        dialog.add(stockLabel); dialog.add(stockField);
        dialog.add(statusLabel); dialog.add(statusCombo);
        dialog.add(updateBtn); dialog.add(cancelBtn);
        
  updateBtn.addActionListener(e -> {
        try {
            String modelName = modelField.getText().trim();
            String type = typeField.getText().trim();
            int year = Integer.parseInt(yearField.getText().trim());
            double price = Double.parseDouble(priceField.getText().trim());
            int stock = Integer.parseInt(stockField.getText().trim());  // ← Add this
            String status = (String) statusCombo.getSelectedItem();
            
            if (modelName.isEmpty() || type.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Please fill all required fields!");
                return;
            }
            
            Vehicle updatedVehicle = new Vehicle(
                vehicleId,
                modelName,
                type,
                year,
                price,
                stock,      
                status
            );
            
            if (model.updateVehicle(updatedVehicle)) {
                JOptionPane.showMessageDialog(dialog, "Vehicle updated successfully!");
                dialog.dispose();
                loadVehicles();
                updateStatistics();
                view.addRecentActivity("Updated vehicle: " + modelName);
            } else {
                JOptionPane.showMessageDialog(dialog, "Failed to update vehicle!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(dialog, "Please enter valid numbers for year, price and stock!");
        }
    });
    
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        dialog.setSize(400, 350);
        dialog.setLocationRelativeTo(view);
        dialog.setVisible(true);
    }
    
    public void deleteVehicle() {
        String vehicleId = view.getSelectedVehicleId();
        if (vehicleId == null) {
            view.showMessage("Please select a vehicle to delete!");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(
            view,
            "Are you sure you want to delete this vehicle?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (model.deleteVehicle(vehicleId)) {
                view.showMessage("Vehicle deleted successfully!");
                loadVehicles();
                updateStatistics();
                view.addRecentActivity("Deleted vehicle ID: " + vehicleId);
            } else {
                view.showMessage("Failed to delete vehicle!");
            }
        }
    }
    
    public void sortByModel() {
        try {
            ArrayList<Vehicle> sortedVehicles = model.sortByModel();
            view.updateVehicleTable(sortedVehicles);
            view.showMessage("Vehicles sorted by model name!");
            view.addRecentActivity("Sorted vehicles by model");
        } catch (Exception e) {
            view.showMessage("Sorting failed!");
        }
    }
    
    public void sortByPrice() {
        try {
            ArrayList<Vehicle> sortedVehicles = model.sortByPrice();
            view.updateVehicleTable(sortedVehicles);
            view.showMessage("Vehicles sorted by price!");
            view.addRecentActivity("Sorted vehicles by price");
        } catch (Exception e) {
            view.showMessage("Sorting failed!");
        }
    }
    
    public void searchVehicle(String searchTerm) {
        if (searchTerm == null || searchTerm.isEmpty()) {
            view.showMessage("Please enter a search term!");
            loadVehicles();
            return;
        }
        
        try {
            // Try exact match first using binary search
            Vehicle exactMatch = model.searchVehicleBinary(searchTerm);
            if (exactMatch != null) {
                ArrayList<Vehicle> singleResult = new ArrayList<>();
                singleResult.add(exactMatch);
                view.updateVehicleTable(singleResult);
                view.showMessage("Found exact match!");
                view.addRecentActivity("Searched for: " + searchTerm);
                return;
            }
            
            // If no exact match, try partial match using linear search
            ArrayList<Vehicle> results = model.searchVehicleLinear(searchTerm);
            if (!results.isEmpty()) {
                view.updateVehicleTable(results);
                view.showMessage("Found " + results.size() + " matches!");
                view.addRecentActivity("Searched for: " + searchTerm);
            } else {
                view.showMessage("No vehicles found matching: " + searchTerm);
                loadVehicles();
            }
        } catch (Exception e) {
            view.showMessage("Search failed: " + e.getMessage());
            loadVehicles();
        }
    }
    
    //  USER METHODS 
    
    public void addUser() {
        JDialog dialog = new JDialog((Frame) null, "Add New User", true);
        dialog.setLayout(new GridLayout(8, 2, 10, 10));
        
        JLabel idLabel = new JLabel("User ID:");
        JTextField idField = new JTextField();
        
        JLabel usernameLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField();
        
        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField();
        
        JLabel fullNameLabel = new JLabel("Full Name:");
        JTextField fullNameField = new JTextField();
        
        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField();
        
        JLabel roleLabel = new JLabel("Role:");
        String[] roles = {"Admin", "Manager", "Customer"};
        JComboBox<String> roleCombo = new JComboBox<>(roles);
        
        JLabel statusLabel = new JLabel("Status:");
        String[] statuses = {"Active", "Inactive"};
        JComboBox<String> statusCombo = new JComboBox<>(statuses);
        
        JButton saveBtn = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");
        
        dialog.add(idLabel); dialog.add(idField);
        dialog.add(usernameLabel); dialog.add(usernameField);
        dialog.add(passwordLabel); dialog.add(passwordField);
        dialog.add(fullNameLabel); dialog.add(fullNameField);
        dialog.add(emailLabel); dialog.add(emailField);
        dialog.add(roleLabel); dialog.add(roleCombo);
        dialog.add(statusLabel); dialog.add(statusCombo);
        dialog.add(saveBtn); dialog.add(cancelBtn);
        
        saveBtn.addActionListener(e -> {
            String id = idField.getText().trim();
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());
            String fullName = fullNameField.getText().trim();
            String email = emailField.getText().trim();
            String role = (String) roleCombo.getSelectedItem();
            String status = (String) statusCombo.getSelectedItem();
            
            if (id.isEmpty() || username.isEmpty() || password.isEmpty() || fullName.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Please fill all required fields!");
                return;
            }
            
            User user = new User(id, username, password, email, role, status, fullName);
            if (model.addUser(user)) {
                JOptionPane.showMessageDialog(dialog, "User added successfully!");
                dialog.dispose();
                loadUsers();
                view.addRecentActivity("Added user: " + username);
            } else {
                JOptionPane.showMessageDialog(dialog, "Username already exists!");
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        dialog.setSize(400, 400);
        dialog.setLocationRelativeTo(view);
        dialog.setVisible(true);
    }
    
    public void editUser() {
        String userId = view.getSelectedUserId();
        if (userId == null) {
            view.showMessage("Please select a user to edit!");
            return;
        }
        
        User userToEdit = null;
        for (User u : model.getAllUsers()) {
            if (u.getId().equals(userId)) {
                userToEdit = u;
                break;
            }
        }
        
        if (userToEdit == null) {
            view.showMessage("User not found!");
            return;
        }
        
        JDialog dialog = new JDialog((Frame) null, "Edit User", true);
        dialog.setLayout(new GridLayout(8, 2, 10, 10));
        
        JLabel idLabel = new JLabel("User ID:");
        JTextField idField = new JTextField(userToEdit.getId());
        idField.setEditable(false);
        
        JLabel usernameLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField(userToEdit.getUsername());
        
        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField();
        passwordField.setText(userToEdit.getPassword());
        
        JLabel fullNameLabel = new JLabel("Full Name:");
        JTextField fullNameField = new JTextField(userToEdit.getFullName());
        
        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField(userToEdit.getEmail());
        
        JLabel roleLabel = new JLabel("Role:");
        String[] roles = {"Admin", "Manager", "Customer"};
        JComboBox<String> roleCombo = new JComboBox<>(roles);
        roleCombo.setSelectedItem(userToEdit.getRole());
        
        JLabel statusLabel = new JLabel("Status:");
        String[] statuses = {"Active", "Inactive"};
        JComboBox<String> statusCombo = new JComboBox<>(statuses);
        statusCombo.setSelectedItem(userToEdit.getStatus());
        
        JButton updateBtn = new JButton("Update");
        JButton cancelBtn = new JButton("Cancel");
        
        dialog.add(idLabel); dialog.add(idField);
        dialog.add(usernameLabel); dialog.add(usernameField);
        dialog.add(passwordLabel); dialog.add(passwordField);
        dialog.add(fullNameLabel); dialog.add(fullNameField);
        dialog.add(emailLabel); dialog.add(emailField);
        dialog.add(roleLabel); dialog.add(roleCombo);
        dialog.add(statusLabel); dialog.add(statusCombo);
        dialog.add(updateBtn); dialog.add(cancelBtn);
        
      updateBtn.addActionListener(e -> {
    String username = usernameField.getText().trim();
    String password = new String(passwordField.getPassword());
    String fullName = fullNameField.getText().trim();
    String email = emailField.getText().trim();
    String role = (String) roleCombo.getSelectedItem();
    String status = (String) statusCombo.getSelectedItem();
    
    if (username.isEmpty() || password.isEmpty() || fullName.isEmpty() || email.isEmpty()) {
        JOptionPane.showMessageDialog(dialog, "Please fill all required fields!");
        return;
    }
    
    User updatedUser = new User(
        userId,      
        username,
        password,
        email,
        role,
        status,
        fullName
    );
    
    if (model.updateUser(updatedUser)) {
        JOptionPane.showMessageDialog(dialog, "User updated successfully!");
        dialog.dispose();
        loadUsers();
        view.addRecentActivity("Updated user: " + username);
    } else {
        JOptionPane.showMessageDialog(dialog, "Failed to update user!");
    }
});
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        dialog.setSize(400, 400);
        dialog.setLocationRelativeTo(view);
        dialog.setVisible(true);
    }
    
    public void deleteUser() {
        String userId = view.getSelectedUserId();
        if (userId == null) {
            view.showMessage("Please select a user to delete!");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(
            view,
            "Are you sure you want to delete this user?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (model.deleteUser(userId)) {
                view.showMessage("User deleted successfully!");
                loadUsers();
                view.addRecentActivity("Deleted user ID: " + userId);
            } else {
                view.showMessage("Failed to delete user!");
            }
        }
    }
    
    //  SALE METHODS 
    
    public void addSale() {
        JDialog dialog = new JDialog((Frame) null, "Add New Sale", true);
        dialog.setLayout(new GridLayout(6, 2, 10, 10));
        
        JLabel saleIdLabel = new JLabel("Sale ID:");
        JTextField saleIdField = new JTextField();
        
        JLabel modelLabel = new JLabel("Car Model:");
        JTextField modelField = new JTextField();
        
        JLabel customerLabel = new JLabel("Customer:");
        JTextField customerField = new JTextField();
        
        JLabel priceLabel = new JLabel("Price:");
        JTextField priceField = new JTextField();
        
        JLabel statusLabel = new JLabel("Status:");
        String[] statuses = {"Complete", "Pending", "Cancelled"};
        JComboBox<String> statusCombo = new JComboBox<>(statuses);
        
        JButton saveBtn = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");
        
        dialog.add(saleIdLabel); dialog.add(saleIdField);
        dialog.add(modelLabel); dialog.add(modelField);
        dialog.add(customerLabel); dialog.add(customerField);
        dialog.add(priceLabel); dialog.add(priceField);
        dialog.add(statusLabel); dialog.add(statusCombo);
        dialog.add(saveBtn); dialog.add(cancelBtn);
        
        saveBtn.addActionListener(e -> {
            try {
                String saleId = saleIdField.getText().trim();
                String modelName = modelField.getText().trim();
                String customer = customerField.getText().trim();
                double price = Double.parseDouble(priceField.getText().trim());
                String status = (String) statusCombo.getSelectedItem();
                
                if (saleId.isEmpty() || modelName.isEmpty() || customer.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Please fill all required fields!");
                    return;
                }
                
                Sale sale = new Sale(saleId, modelName, customer, price, status);
                if (model.addSale(sale)) {
                    JOptionPane.showMessageDialog(dialog, "Sale added successfully!");
                    dialog.dispose();
                    loadSales();
                    
                    // Update vehicle status to Sold
                   // Update vehicle status and stock when sale is made
for (Vehicle v : model.getAllVehicles()) {
    if (v.getModel().equals(modelName) && v.getStatus().equals("Available")) {
        v.setStatus("Sold");
        
        // Decrease stock by 1
        int currentStock = v.getStock();
        if (currentStock > 0) {
            v.setStock(currentStock - 1);
        }
        
        // If stock reaches 0, change status
        if (v.getStock() == 0) {
            v.setStatus("Out of Stock");
        }
        
        model.updateVehicle(v);
        break;
    }
}
                    loadVehicles();
                    updateStatistics();
                    view.addRecentActivity("Added sale: " + modelName + " to " + customer);
                } else {
                    JOptionPane.showMessageDialog(dialog, "Failed to add sale!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Please enter valid price!");
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(view);
        dialog.setVisible(true);
    }
    
    public void editSale() {
        String saleId = view.getSelectedSaleId();
        if (saleId == null) {
            view.showMessage("Please select a sale to edit!");
            return;
        }
        
        Sale saleToEdit = null;
        for (Sale s : model.getAllSales()) {
            if (s.getSaleId().equals(saleId)) {
                saleToEdit = s;
                break;
            }
        }
        
        if (saleToEdit == null) {
            view.showMessage("Sale not found!");
            return;
        }
        
        JDialog dialog = new JDialog((Frame) null, "Edit Sale", true);
        dialog.setLayout(new GridLayout(6, 2, 10, 10));
        
        JLabel saleIdLabel = new JLabel("Sale ID:");
        JTextField saleIdField = new JTextField(saleToEdit.getSaleId());
        saleIdField.setEditable(false);
        
        JLabel modelLabel = new JLabel("Car Model:");
        JTextField modelField = new JTextField(saleToEdit.getCarModel());
        
        JLabel customerLabel = new JLabel("Customer:");
        JTextField customerField = new JTextField(saleToEdit.getCustomer());
        
        JLabel priceLabel = new JLabel("Price:");
        JTextField priceField = new JTextField(String.valueOf(saleToEdit.getPrice()));
        
        JLabel statusLabel = new JLabel("Status:");
        String[] statuses = {"Complete", "Pending", "Cancelled"};
        JComboBox<String> statusCombo = new JComboBox<>(statuses);
        statusCombo.setSelectedItem(saleToEdit.getStatus());
        
        JButton updateBtn = new JButton("Update");
        JButton cancelBtn = new JButton("Cancel");
        
        dialog.add(saleIdLabel); dialog.add(saleIdField);
        dialog.add(modelLabel); dialog.add(modelField);
        dialog.add(customerLabel); dialog.add(customerField);
        dialog.add(priceLabel); dialog.add(priceField);
        dialog.add(statusLabel); dialog.add(statusCombo);
        dialog.add(updateBtn); dialog.add(cancelBtn);
        
        updateBtn.addActionListener(e -> {
            try {
                String modelName = modelField.getText().trim();
                String customer = customerField.getText().trim();
                double price = Double.parseDouble(priceField.getText().trim());
                String status = (String) statusCombo.getSelectedItem();
                
                if (modelName.isEmpty() || customer.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Please fill all required fields!");
                    return;
                }
                
                Sale updatedSale = new Sale(saleId, modelName, customer, price, status);
                
                if (model.updateSale(updatedSale)) {
                    JOptionPane.showMessageDialog(dialog, "Sale updated successfully!");
                    dialog.dispose();
                    loadSales();
                    view.addRecentActivity("Updated sale: " + modelName);
                } else {
                    JOptionPane.showMessageDialog(dialog, "Failed to update sale!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Please enter valid price!");
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(view);
        dialog.setVisible(true);
    }
    
    public void logout() {
        int confirm = JOptionPane.showConfirmDialog(
            view,
            "Are you sure you want to logout?",
            "Confirm Logout",
            JOptionPane.YES_NO_OPTION
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            view.dispose();
            
            try {
                datastructurecourcework.view.login loginView = new datastructurecourcework.view.login();
                loginView.setVisible(true);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error loading login screen!");
            }
        }
    }
}