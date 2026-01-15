/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datastructurecourcework.model;

public class loginmodel {  
    private String username;
    private String password;
    private String role;
    
    public loginmodel() {
        // Empty constructor
    }
    
    public loginmodel(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }
    
    // Getters and Setters
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
    
    // Validation method
    public boolean validateLogin() {
        // Hardcoded validation 
        if (username == null || password == null || role == null) {
            return false;
        }
        
        // Check admin credentials
        if (role.equals("Admin") && username.equals("admin") && password.equals("admin123")) {
            return true;
        }
        
        // Check customer credentials
        if (role.equals("Customer") && username.equals("customer") && password.equals("customer123")) {
            return true;
        }
        
        return false;
    }
}