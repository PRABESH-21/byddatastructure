package datastructurecourcework.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Model class for Test Drive Bookings
 */
public class TestDriveBooking {
    private String id;
    private String customerName;
    private String timeSlot;
    private String carModel;
    private String status;
    private String bookingDate;
    
    /**
     * Constructor with all parameters
     */
    public TestDriveBooking(String id, String customerName, String timeSlot, String carModel, String status) {
        this.id = id;
        this.customerName = customerName;
        this.timeSlot = timeSlot;
        this.carModel = carModel;
        this.status = status;
        this.bookingDate = getCurrentDate();
    }
    
    /**
     * Constructor with custom booking date
     */
    public TestDriveBooking(String id, String customerName, String timeSlot, String carModel, String status, String bookingDate) {
        this.id = id;
        this.customerName = customerName;
        this.timeSlot = timeSlot;
        this.carModel = carModel;
        this.status = status;
        this.bookingDate = bookingDate;
    }
    
    /**
     * Get current date in formatted string
     */
    private String getCurrentDate() {
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return today.format(formatter);
    }
    
    // ============ GETTERS AND SETTERS ============
    
    public String getId() { 
        return id; 
    }
    
    public void setId(String id) { 
        this.id = id; 
    }
    
    public String getCustomerName() { 
        return customerName; 
    }
    
    public void setCustomerName(String customerName) { 
        this.customerName = customerName; 
    }
    
    public String getTimeSlot() { 
        return timeSlot; 
    }
    
    public void setTimeSlot(String timeSlot) { 
        this.timeSlot = timeSlot; 
    }
    
    public String getCarModel() { 
        return carModel; 
    }
    
    public void setCarModel(String carModel) { 
        this.carModel = carModel; 
    }
    
    public String getStatus() { 
        return status; 
    }
    
    public void setStatus(String status) { 
        this.status = status; 
    }
    
    public String getBookingDate() { 
        return bookingDate; 
    }
    
    public void setBookingDate(String bookingDate) { 
        this.bookingDate = bookingDate; 
    }
    
    // ============ UTILITY METHODS ============
    
    /**
     * Check if booking is active 
     * @return true if status is Pending or Confirmed
     */
    public boolean isActive() {
        return "Pending".equals(status) || "Confirmed".equals(status);
    }
    
    /**
     *  to check if booking is pending
     * @return true if status is Pending
     */
    public boolean isPending() {
        return "Pending".equals(status);
    }
    
    /**
     * TO Check if booking is confirmed
     * @return true if status is Confirmed
     */
    public boolean isConfirmed() {
        return "Confirmed".equals(status);
    }
    
    /**
     *  TO  Check if booking is cancelled
     * @return true if status is Cancelled
     */
    public boolean isCancelled() {
        return "Cancelled".equals(status);
    }
    
    /**
     * Check if booking is completed
     * @return true if status is Completed
     */
    public boolean isCompleted() {
        return "Completed".equals(status);
    }
    
    /**
     * Confirm the booking
     */
    public void confirm() {
        this.status = "Confirmed";
    }
    
    /**
     * Cancel the booking
     */
    public void cancel() {
        this.status = "Cancelled";
    }
    
    /**
     * Mark booking as completed
     */
    public void complete() {
        this.status = "Completed";
    }
    
    /**
     * Get formatted booking details
     * @return Formatted string with booking details
     */
    public String getFormattedDetails() {
        return String.format(
            "Booking ID: %s\n" +
            "Customer: %s\n" +
            "Car Model: %s\n" +
            "Time Slot: %s\n" +
            "Date: %s\n" +
            "Status: %s",
            id, customerName, carModel, timeSlot, bookingDate, status
        );
    }
    
    /**
     * Check if this booking conflicts with another booking
     * @param other Another TestDriveBooking
     * @return true if bookings conflict (same car, date, and time)
     */
    public boolean conflictsWith(TestDriveBooking other) {
        return this.carModel.equals(other.carModel) &&
               this.bookingDate.equals(other.bookingDate) &&
               this.timeSlot.equals(other.timeSlot) &&
               this.isActive() && other.isActive();
    }
    
    // ============ OVERRIDE METHODS ============
    
    /**
     * Convert booking to CSV format string
     */
    @Override
    public String toString() {
        return id + "," + customerName + "," + timeSlot + "," + carModel + "," + bookingDate + "," + status;
    }
    
    /**
     * Check equality based on booking ID
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        TestDriveBooking other = (TestDriveBooking) obj;
        return id != null && id.equals(other.id);
    }
    
    
    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
    
   
    public TestDriveBooking clone() {
        return new TestDriveBooking(id, customerName, timeSlot, carModel, status, bookingDate);
    }
}