package datastructurecourcework.model;

import java.util.ArrayList;

/**
 *  class to manage sales across admin and customer modules
 * This ensures both admin and customer access the same sales data
 */
public class SalesManager {
    private static SalesManager instance;
    private ArrayList<Sale> sales;
    private int nextSaleNumber;
    
    // Private constructor for Singleton pattern
    private SalesManager() {
        sales = new ArrayList<>();
        nextSaleNumber = 4; // Start from 4 since we have 3 sample sales
        initializeSampleData();
    }
    
    /**
     * Get the single instance of SalesManager 
     */
    public static SalesManager getInstance() {
        if (instance == null) {
            instance = new SalesManager();
        }
        return instance;
    }
    
    /**
     * Initialize with sample sales data
     */
    private void initializeSampleData() {
        sales.add(new Sale("S001", "BYD SEAL", "Prakash Khanal", 19500000.0, "Complete"));
        sales.add(new Sale("S002", "BYD SEALION 7", "Pramod Khanal", 7499000.0, "Complete"));
        sales.add(new Sale("S003", "BYD ATTO 1", "Ram Karki", 3299000.0, "Complete"));
    }
    
    /**
     * Add a new sale
     * @param sale The sale to add
     * @return true if successful, false if sale ID already exists
     */
    public boolean addSale(Sale sale) {
        // Check for duplicate sale ID
        for (Sale s : sales) {
            if (s.getSaleId().equals(sale.getSaleId())) {
                return false;
            }
        }
        sales.add(sale);
        return true;
    }
    
    /**
     * Update an existing sale
     * @param updatedSale The updated sale data
     * @return true if successful, false if sale not found
     */
    public boolean updateSale(Sale updatedSale) {
        for (int i = 0; i < sales.size(); i++) {
            if (sales.get(i).getSaleId().equals(updatedSale.getSaleId())) {
                sales.set(i, updatedSale);
                return true;
            }
        }
        return false;
    }
    
    /**
     * Delete a sale by ID
     * @param saleId The ID of the sale to delete
     * @return true if successful, false if sale not found
     */
    public boolean deleteSale(String saleId) {
        for (int i = 0; i < sales.size(); i++) {
            if (sales.get(i).getSaleId().equals(saleId)) {
                sales.remove(i);
                return true;
            }
        }
        return false;
    }
    
    /**
     * Get all sales
     * @return A copy of the sales list
     */
    public ArrayList<Sale> getAllSales() {
        return new ArrayList<>(sales);
    }
    
    /**
     * Get a sale by ID
     * @param saleId The ID of the sale to find
     * @return The sale object or null if not found
     */
    public Sale getSaleById(String saleId) {
        for (Sale sale : sales) {
            if (sale.getSaleId().equals(saleId)) {
                return sale;
            }
        }
        return null;
    }
    
    /**
     * Generate a unique sale ID
     * @return A new unique sale ID (format: S001, S002, etc.)
     */
    public String generateSaleId() {
        String saleId = String.format("S%03d", nextSaleNumber);
        nextSaleNumber++;
        return saleId;
    }
    
    /**
     * Get sales by customer name
     * @param customerName The customer name to search for
     * @return List of sales for that customer
     */
    public ArrayList<Sale> getSalesByCustomer(String customerName) {
        ArrayList<Sale> customerSales = new ArrayList<>();
        for (Sale sale : sales) {
            if (sale.getCustomer().equalsIgnoreCase(customerName)) {
                customerSales.add(sale);
            }
        }
        return customerSales;
    }
    
    /**
     * Get sales by car model
     * @param carModel The car model to search for
     * @return List of sales for that car model
     */
    public ArrayList<Sale> getSalesByCarModel(String carModel) {
        ArrayList<Sale> modelSales = new ArrayList<>();
        for (Sale sale : sales) {
            if (sale.getCarModel().equalsIgnoreCase(carModel)) {
                modelSales.add(sale);
            }
        }
        return modelSales;
    }
    
    /**
     * Get sales by status
     * @param status The status to filter by (Complete, Pending, Cancelled)
     * @return List of sales with that status
     */
    public ArrayList<Sale> getSalesByStatus(String status) {
        ArrayList<Sale> statusSales = new ArrayList<>();
        for (Sale sale : sales) {
            if (sale.getStatus().equalsIgnoreCase(status)) {
                statusSales.add(sale);
            }
        }
        return statusSales;
    }
    
    /**
     * Get total number of sales
     * @return Total count of all sales
     */
    public int getTotalSalesCount() {
        return sales.size();
    }
    
    /**
     * Get  revenue from completed sales
     * @return Total revenue amount
     */
    public double getTotalRevenue() {
        double total = 0;
        for (Sale sale : sales) {
            if ("Complete".equals(sale.getStatus())) {
                total += sale.getPrice();
            }
        }
        return total;
    }
    
    /**
     * count the  completed sales
     * @return Number of completed sales
     */
    public int getCompletedSalesCount() {
        int count = 0;
        for (Sale sale : sales) {
            if ("Complete".equals(sale.getStatus())) {
                count++;
            }
        }
        return count;
    }
    
    /**
     *  count the  pending sales
     * @return Number of pending sales
     */
    public int getPendingSalesCount() {
        int count = 0;
        for (Sale sale : sales) {
            if ("Pending".equals(sale.getStatus())) {
                count++;
            }
        }
        return count;
    }
    
    /**
     * Clear all sales 
     */
    public void clearAllSales() {
        sales.clear();
        nextSaleNumber = 1;
    }
}