package datastructurecourcework.model;

public class Vehicle {
    private String vehicleId;
    private String model;
    private String type;
    private int year;
    private double price;
    private int stock;      
    private String status;
    
    // Updated constructor
    public Vehicle(String vehicleId, String model, String type, int year, double price, int stock, String status) {
        this.vehicleId = vehicleId;
        this.model = model;
        this.type = type;
        this.year = year;
        this.price = price;
        this.stock = stock;
        this.status = status;
    }
    
    // Getters and Setters
    public String getVehicleId() { return vehicleId; }
    public void setVehicleId(String vehicleId) { this.vehicleId = vehicleId; }
    
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public int getStock() { return stock; }      
    public void setStock(int stock) { this.stock = stock; }  
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return vehicleId + "," + model + "," + type + "," + year + "," + price + "," + stock + "," + status;
    }
}