package datastructurecourcework.model;

public class User {
    private String id;
    private String username;
    private String password;
    private String email;
    private String role;
    private String status;
    private String fullName;
    
    // Constructor without fullName
    public User(String id, String username, String password, String email, String role, String status) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.email = email;
        this.role = role;
        this.status = status;
        this.fullName = "";
    }
    
    // Constructor with fullName
    public User(String id, String username, String password, String email, String role, String status, String fullName) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.email = email;
        this.role = role;
        this.status = status;
        this.fullName = fullName;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    
    @Override
    public String toString() {
        // Include fullName in toString for better debugging
        return id + "," + username + "," + fullName + "," + email + "," + role + "," + status;
    }
}