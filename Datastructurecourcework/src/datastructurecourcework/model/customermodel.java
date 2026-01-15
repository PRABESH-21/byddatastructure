package datastructurecourcework.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class customermodel {
    // Data structures
    private ArrayList<TestDriveBooking> testDriveBookings;
    private Queue<Vehicle> recentlyViewed;  // Recently viewed vehicles (Queue)
    private Stack<String> browsingHistory;  // Browsing history (Stack)
    
    public customermodel() {
        testDriveBookings = new ArrayList<>();
        recentlyViewed = new LinkedList<>();
        browsingHistory = new Stack<>();
    }
    
    //  VEHICLE METHODS (Use VehicleManager) 
    
    public ArrayList<Vehicle> getAllVehicles() {
        return VehicleManager.getInstance().getAllVehicles();
    }
    
    public Vehicle getVehicleByModel(String model) {
        return VehicleManager.getInstance().getVehicleByModel(model);
    }
    
    // Binary Search Algorithm for exact match
    public Vehicle searchVehicleBinary(String model) {
        return VehicleManager.getInstance().searchVehicleBinary(model);
    }
    
    // Linear Search Algorithm for partial matches
    public ArrayList<Vehicle> searchVehicleLinear(String keyword) {
        return VehicleManager.getInstance().searchVehicleLinear(keyword);
    }
    
    // Quick Sort Algorithm by Price
    public ArrayList<Vehicle> sortByPrice() {
        return VehicleManager.getInstance().sortByPrice();
    }
    
    // Bubble Sort Algorithm by Year
    public ArrayList<Vehicle> sortByYear() {
        return VehicleManager.getInstance().sortByYear();
    }
    
    //  TEST DRIVE BOOKING METHODS
    
    public boolean bookTestDrive(TestDriveBooking booking) {
        // Check if vehicle is available
        Vehicle vehicle = getVehicleByModel(booking.getCarModel());
        if (vehicle == null) {
            return false;
        }
        
        // Check if time slot is already booked for the SAME DATE
        for (TestDriveBooking b : testDriveBookings) {
            // Only check active bookings (not cancelled or completed)
            if (b.isActive() && 
                b.getCarModel().equals(booking.getCarModel()) && 
                b.getTimeSlot().equals(booking.getTimeSlot()) &&
                b.getBookingDate().equals(booking.getBookingDate())) {
                return false;
            }
        }
        
        testDriveBookings.add(booking);
        return true;
    }
    
    public boolean cancelTestDrive(String bookingId) {
        for (int i = 0; i < testDriveBookings.size(); i++) {
            if (testDriveBookings.get(i).getId().equals(bookingId)) {
                testDriveBookings.remove(i);
                return true;
            }
        }
        return false;
    }
    
    public ArrayList<TestDriveBooking> getCustomerBookings(String customerName) {
        ArrayList<TestDriveBooking> customerBookings = new ArrayList<>();
        for (TestDriveBooking booking : testDriveBookings) {
            if (booking.getCustomerName().equalsIgnoreCase(customerName)) {
                customerBookings.add(booking);
            }
        }
        return customerBookings;
    }
    
    public ArrayList<TestDriveBooking> getAllTestDriveBookings() {
        return new ArrayList<>(testDriveBookings);
    }
    
    public TestDriveBooking getBookingById(String bookingId) {
        for (TestDriveBooking booking : testDriveBookings) {
            if (booking.getId().equals(bookingId)) {
                return booking;
            }
        }
        return null;
    }
    
    // RECENTLY VIEWED QUEUE 
    
    public void addToRecentlyViewed(Vehicle vehicle) {
        // Remove if already exists to avoid duplicates
        recentlyViewed.removeIf(v -> v.getVehicleId().equals(vehicle.getVehicleId()));
        
        recentlyViewed.add(vehicle);
        
        // Limit queue size to 5
        while (recentlyViewed.size() > 5) {
            recentlyViewed.poll();
        }
    }
    
    public Queue<Vehicle> getRecentlyViewed() {
        return new LinkedList<>(recentlyViewed);
    }
    
    //  BROWSING HISTORY STACK
    public void addToBrowsingHistory(String page) {
        browsingHistory.push(page);
        
        // Limit stack size to 10
        while (browsingHistory.size() > 10) {
            browsingHistory.remove(0);
        }
    }
    
    public Stack<String> getBrowsingHistory() {
        return (Stack<String>) browsingHistory.clone();
    }
    
    public String goBack() {
        if (!browsingHistory.isEmpty()) {
            return browsingHistory.pop();
        }
        return null;
    }
    
    //  VEHICLE PURCHASE Use VehicleManager 
    
    public boolean purchaseVehicle(String model) {
        // Use  VehicleManager so admin sees the update
        return VehicleManager.getInstance().purchaseVehicle(model);
    }
    
    //  STATISTICS METHODS Use VehicleManager
    
    public int getAvailableVehicleCount() {
        return VehicleManager.getInstance().getAvailableVehicles();
    }
    
    public double getTotalInventoryValue() {
        return VehicleManager.getInstance().getTotalInventoryValue();
    }
    
    public Vehicle getMostExpensiveVehicle() {
        return VehicleManager.getInstance().getMostExpensiveVehicle();
    }
    
    public Vehicle getMostAffordableVehicle() {
        return VehicleManager.getInstance().getMostAffordableVehicle();
    }
}
