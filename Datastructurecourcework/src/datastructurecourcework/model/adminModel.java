package datastructurecourcework.model;

import java.util.ArrayList;


import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class adminModel {
    // Data structures
   
    private ArrayList<User> users;
   
    private Queue<String> recentActivities;  // For recent activities queue
    private Stack<String> actionHistory;     // For undo operations
    
    public adminModel() {
        
        users = new ArrayList<>();
       
        recentActivities = new LinkedList<>();
        actionHistory = new Stack<>();
        
        initializeSampleData();
    }
    
    private void initializeSampleData() {
        
        // Add sample users (with fullName parameter)
        users.add(new User("1", "admin", "admin123", "Admin@byd.com", "Admin", "Active", "System Admin"));
        users.add(new User("2", "manager", "manager123", "manager@byd.com", "Manager", "Active", "Prabesh Khanal"));
        users.add(new User("3", "customer1", "customer123", "customer1@gmail.com", "Customer", "Active", "Ram Karki"));
        
        
        // Add sample activities
        addRecentActivity("Customer Ram Karki booked test ride for BYD ATTO 1");
        addRecentActivity("Customer Prakash Khanal purchased BYD SEAl");
        addRecentActivity("Customer Pramod Khanal purchased BYD SEAlion 7");
    }
    
    //  VEHICLE MANAGEMENT 
    
     public boolean addVehicle(Vehicle vehicle) {
        boolean success = VehicleManager.getInstance().addVehicle(vehicle);
        if (success) {
            actionHistory.push("ADD_VEHICLE:" + vehicle.getVehicleId());
            addRecentActivity("Admin added new vehicle: " + vehicle.getModel());
        }
        return success;
    }
    
    public boolean updateVehicle(Vehicle updatedVehicle) {
        boolean success = VehicleManager.getInstance().updateVehicle(updatedVehicle);
        if (success) {
            actionHistory.push("UPDATE_VEHICLE:" + updatedVehicle.getVehicleId());
            addRecentActivity("Admin updated vehicle: " + updatedVehicle.getModel());
        }
        return success;
    }
    
    public boolean deleteVehicle(String vehicleId) {
        boolean success = VehicleManager.getInstance().deleteVehicle(vehicleId);
        if (success) {
            actionHistory.push("DELETE_VEHICLE:" + vehicleId);
            addRecentActivity("Admin deleted vehicle ID: " + vehicleId);
        }
        return success;
    }
    
    public Vehicle searchVehicleBinary(String model) {
        return VehicleManager.getInstance().searchVehicleBinary(model);
    }
    
    public ArrayList<Vehicle> searchVehicleLinear(String keyword) {
        return VehicleManager.getInstance().searchVehicleLinear(keyword);
    }
    
    public ArrayList<Vehicle> sortByModel() {
        return VehicleManager.getInstance().sortByModel();
    }
    
    public ArrayList<Vehicle> sortByPrice() {
        return VehicleManager.getInstance().sortByPrice();
    }
    
    public ArrayList<Vehicle> getAllVehicles() {
        return VehicleManager.getInstance().getAllVehicles();
    }
    //  USER MANAGEMENT 
    
    public boolean addUser(User user) {
        for (User u : users) {
            if (u.getUsername().equals(user.getUsername())) {
                return false;
            }
        }
        users.add(user);
        actionHistory.push("ADD_USER:" + user.getId());
        addRecentActivity("Admin added new user: " + user.getUsername());
        return true;
    }
    
    public boolean updateUser(User updatedUser) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equals(updatedUser.getId())) {
                String oldData = users.get(i).toString();
                users.set(i, updatedUser);
                actionHistory.push("UPDATE_USER:" + updatedUser.getId() + ":" + oldData);
                addRecentActivity("Admin updated user: " + updatedUser.getUsername());
                return true;
            }
        }
        return false;
    }
    
    public boolean deleteUser(String userId) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equals(userId)) {
                User deleted = users.get(i);
                String deletedData = deleted.toString();
                actionHistory.push("DELETE_USER:" + deletedData);
                users.remove(i);
                addRecentActivity("Admin deleted user ID: " + userId);
                return true;
            }
        }
        return false;
    }
    
    public ArrayList<User> getAllUsers() {
        return new ArrayList<>(users);
    }
    
   
    
   //  SALES MANAGEMENT

public boolean addSale(Sale sale) {
    // Use  SalesManager
    boolean success = SalesManager.getInstance().addSale(sale);
    if (success) {
        actionHistory.push("ADD_SALE:" + sale.getSaleId());
        addRecentActivity("New sale recorded: " + sale.getCarModel() + " sold to " + sale.getCustomer());
    }
    return success;
}

public boolean updateSale(Sale updatedSale) {
    // Use  SalesManager
    boolean success = SalesManager.getInstance().updateSale(updatedSale);
    if (success) {
        actionHistory.push("UPDATE_SALE:" + updatedSale.getSaleId());
        addRecentActivity("Sale updated: " + updatedSale.getCarModel());
    }
    return success;
}

public ArrayList<Sale> getAllSales() {
    // Get sales from  SalesManager
    return SalesManager.getInstance().getAllSales();
}
    //  STATISTICS 
    
    
    
public int getTotalVehicles() {
        return VehicleManager.getInstance().getTotalVehicles();
    }
    
    public int getAvailableVehicles() {
        return VehicleManager.getInstance().getAvailableVehicles();
    }
    
   public int getSoldVehicles() {
    return SalesManager.getInstance().getCompletedSalesCount();
}
    
    // RECENT ACTIVITIES QUEUE 
    
    public void addRecentActivity(String activity) {
        recentActivities.add(activity);
        if (recentActivities.size() > 10) {
            recentActivities.poll();
        }
    }
    
    public Queue<String> getRecentActivities() {
        return new LinkedList<>(recentActivities);
    }
    
    //  UNDO OPERATION (STACK) 
    
    public boolean undoLastAction() {
        if (!actionHistory.isEmpty()) {
            String lastAction = actionHistory.pop();
            addRecentActivity("Undo performed: " + lastAction.split(":")[0]);
            return true;
        }
        return false;
    }
    
    public Stack<String> getActionHistory() {
        return (Stack<String>) actionHistory.clone();
    }
}