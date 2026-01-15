package datastructurecourcework.model;

public class Sale {
    private String saleId;
    private String carModel;
    private String customer;
    private double price;
    private String status;
    
    public Sale(String saleId, String carModel, String customer, double price, String status) {
        this.saleId = saleId;
        this.carModel = carModel;
        this.customer = customer;
        this.price = price;
        this.status = status;
    }
    
    // Getters and Setters
    public String getSaleId() { return saleId; }
    public void setSaleId(String saleId) { this.saleId = saleId; }
    
    public String getCarModel() { return carModel; }
    public void setCarModel(String carModel) { this.carModel = carModel; }
    
    public String getCustomer() { return customer; }
    public void setCustomer(String customer) { this.customer = customer; }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return saleId + "," + carModel + "," + customer + "," + price + "," + status;
    }
}