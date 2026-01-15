/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datastructurecourcework.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * class to manage vehicles across admin and customer modules
 * This ensures both admin and customer access the same vehicle inventory
 */
public class VehicleManager {
    private static VehicleManager instance;
    private ArrayList<Vehicle> vehicles;
    
    // Private constructor for Singleton pattern
    private VehicleManager() {
        vehicles = new ArrayList<>();
        initializeSampleData();
    }
    
    /**
     * Get the single instance of VehicleManager (Singleton pattern)
     */
    public static VehicleManager getInstance() {
        if (instance == null) {
            instance = new VehicleManager();
        }
        return instance;
    }
    
    /**
     * Initialize with sample vehicle data
     */
    private void initializeSampleData() {
        vehicles.add(new Vehicle("1", "BYD ATTO 1", "Compact SUV", 2024, 3299000.0, 6, "Available"));
        vehicles.add(new Vehicle("2", "BYD Dolphin", "Electric hatchback", 2023, 411500.0, 5, "Available"));
        vehicles.add(new Vehicle("3", "BYD SEAlion 7", "Premium SUV", 2025, 7499000.0, 7, "Available"));
        vehicles.add(new Vehicle("4", "BYD SEAL", "Luxury Sedan", 2024, 19500000.0, 2, "Available"));
    }
    
    //  BASIC CRUD OPERATIONS 
    
    /**
     * Add a new vehicle
     */
    public boolean addVehicle(Vehicle vehicle) {
        // Check for duplicate ID
        for (Vehicle v : vehicles) {
            if (v.getVehicleId().equals(vehicle.getVehicleId())) {
                return false;
            }
        }
        vehicles.add(vehicle);
        return true;
    }
    
    /**
     * Update an existing vehicle
     */
    public boolean updateVehicle(Vehicle updatedVehicle) {
        for (int i = 0; i < vehicles.size(); i++) {
            if (vehicles.get(i).getVehicleId().equals(updatedVehicle.getVehicleId())) {
                vehicles.set(i, updatedVehicle);
                return true;
            }
        }
        return false;
    }
    
    /**
     * Delete a vehicle by ID
     */
    public boolean deleteVehicle(String vehicleId) {
        for (int i = 0; i < vehicles.size(); i++) {
            if (vehicles.get(i).getVehicleId().equals(vehicleId)) {
                vehicles.remove(i);
                return true;
            }
        }
        return false;
    }
    
    /**
     * Get all vehicles
     */
    public ArrayList<Vehicle> getAllVehicles() {
        return new ArrayList<>(vehicles);
    }
    
    /**
     * Get vehicle by ID
     */
    public Vehicle getVehicleById(String vehicleId) {
        for (Vehicle v : vehicles) {
            if (v.getVehicleId().equals(vehicleId)) {
                return v;
            }
        }
        return null;
    }
    
    /**
     * Get vehicle by model name
     */
    public Vehicle getVehicleByModel(String model) {
        for (Vehicle v : vehicles) {
            if (v.getModel().equalsIgnoreCase(model) && 
                ("Available".equals(v.getStatus()) || "In Stock".equals(v.getStatus()))) {
                return v;
            }
        }
        return null;
    }
    
    // SEARCH OPERATIONS 
    
    /**
     * Binary Search for exact match (requires sorted data)
     */
    public Vehicle searchVehicleBinary(String model) {
        ArrayList<Vehicle> sortedVehicles = new ArrayList<>(vehicles);
        Collections.sort(sortedVehicles, Comparator.comparing(Vehicle::getModel));
        
        int left = 0;
        int right = sortedVehicles.size() - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            String midModel = sortedVehicles.get(mid).getModel();
            int comparison = model.compareToIgnoreCase(midModel);
            
            if (comparison == 0) {
                return sortedVehicles.get(mid);
            } else if (comparison < 0) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return null;
    }
    
    /**
     * Linear Search for partial matches
     */
    public ArrayList<Vehicle> searchVehicleLinear(String keyword) {
        ArrayList<Vehicle> results = new ArrayList<>();
        keyword = keyword.toLowerCase();
        
        for (Vehicle v : vehicles) {
            if (v.getModel().toLowerCase().contains(keyword) ||
                v.getType().toLowerCase().contains(keyword) ||
                String.valueOf(v.getYear()).contains(keyword) ||
                v.getStatus().toLowerCase().contains(keyword)) {
                results.add(v);
            }
        }
        return results;
    }
    
    //  SORTING OPERATIONS 
    /**
     * Quick Sort by Model
     */
    public ArrayList<Vehicle> sortByModel() {
        ArrayList<Vehicle> sorted = new ArrayList<>(vehicles);
        quickSortByModel(sorted, 0, sorted.size() - 1);
        return sorted;
    }
    
    private void quickSortByModel(ArrayList<Vehicle> list, int low, int high) {
        if (low < high) {
            int pi = partitionByModel(list, low, high);
            quickSortByModel(list, low, pi - 1);
            quickSortByModel(list, pi + 1, high);
        }
    }
    
    private int partitionByModel(ArrayList<Vehicle> list, int low, int high) {
        String pivot = list.get(high).getModel();
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            if (list.get(j).getModel().compareTo(pivot) <= 0) {
                i++;
                Collections.swap(list, i, j);
            }
        }
        Collections.swap(list, i + 1, high);
        return i + 1;
    }
    
    /**
     * Bubble Sort by Price
     */
    public ArrayList<Vehicle> sortByPrice() {
        ArrayList<Vehicle> sorted = new ArrayList<>(vehicles);
        bubbleSortByPrice(sorted);
        return sorted;
    }
    
    private void bubbleSortByPrice(ArrayList<Vehicle> list) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).getPrice() > list.get(j + 1).getPrice()) {
                    Collections.swap(list, j, j + 1);
                }
            }
        }
    }
    
    /**
     * Bubble Sort by Year
     */
    public ArrayList<Vehicle> sortByYear() {
        ArrayList<Vehicle> sorted = new ArrayList<>(vehicles);
        bubbleSortByYear(sorted);
        return sorted;
    }
    
    private void bubbleSortByYear(ArrayList<Vehicle> list) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).getYear() > list.get(j + 1).getYear()) {
                    Collections.swap(list, j, j + 1);
                }
            }
        }
    }
    
    // PURCHASE OPERATION 
    
    /**
     * Purchase a vehicle - decreases stock and updates status
     * @return true if purchase successful, false if out of stock or not found
     */
    public boolean purchaseVehicle(String model) {
        for (Vehicle v : vehicles) {
            if (v.getModel().equalsIgnoreCase(model) && 
                ("Available".equals(v.getStatus()) || "In Stock".equals(v.getStatus()))) {
                if (v.getStock() > 0) {
                    // ✅ DECREASE STOCK BY 1
                    v.setStock(v.getStock() - 1);
                    
                    // ✅ UPDATE STATUS IF OUT OF STOCK
                    if (v.getStock() == 0) {
                        v.setStatus("Out of Stock");
                    }
                    
                    return true;
                }
            }
        }
        return false;
    }
    
    //  STATISTICS METHODS 
    
    /**
     * Get total stock of all vehicles
     */
    public int getTotalVehicles() {
        int totalStock = 0;
        for (Vehicle v : vehicles) {
            totalStock += v.getStock();
        }
        return totalStock;
    }
    
    /**
     * Get available stock count
     */
    public int getAvailableVehicles() {
        int availableStock = 0;
        for (Vehicle v : vehicles) {
            if ("Available".equals(v.getStatus())) {
                availableStock += v.getStock();
            }
        }
        return availableStock;
    }
    
    /**
     * Get total inventory value
     */
    public double getTotalInventoryValue() {
        double total = 0;
        for (Vehicle v : vehicles) {
            total += v.getPrice() * v.getStock();
        }
        return total;
    }
    
    /**
     * Get most expensive vehicle
     */
    public Vehicle getMostExpensiveVehicle() {
        if (vehicles.isEmpty()) return null;
        
        Vehicle mostExpensive = vehicles.get(0);
        for (Vehicle v : vehicles) {
            if (v.getPrice() > mostExpensive.getPrice()) {
                mostExpensive = v;
            }
        }
        return mostExpensive;
    }
    
    /**
     * Get most affordable vehicle
     */
    public Vehicle getMostAffordableVehicle() {
        if (vehicles.isEmpty()) return null;
        
        Vehicle mostAffordable = vehicles.get(0);
        for (Vehicle v : vehicles) {
            if (v.getPrice() < mostAffordable.getPrice()) {
                mostAffordable = v;
            }
        }
        return mostAffordable;
    }
    
    /**
     * Clear all vehicles (for testing only)
     */
    public void clearAllVehicles() {
        vehicles.clear();
    }
}