package datastructurecourcework.controller;

import datastructurecourcework.model.loginmodel;
import datastructurecourcework.view.login;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class logincontroller {  
    private login view;
    private loginmodel model;  
    
    public logincontroller(login view) {  
        this.view = view;
        this.model = new loginmodel();  
        
        // Initialize controller
        initController();
    }
    
    private void initController() {
        // Add action listener to login button
        view.getLoginButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performLogin();
            }
        });
    }
    
    private void performLogin() {
        try {
            // Get data from view
            String username = new String(view.getUsernameField().getPassword());
            String password = new String(view.getPasswordField().getPassword());
            String role = (String) view.getRoleComboBox().getSelectedItem();
            
            // Trim whitespace
            username = username.trim();
            role = role.trim();
            
            // Set data to model
            model.setUsername(username);
            model.setPassword(password);
            model.setRole(role);
            
            // Validate login
            if (model.validateLogin()) {
                view.showMessage("Login Successful! Welcome " + username);
                
                // Navigate to appropriate page based on role
                navigateToNextPage(role);
                
                // Clear fields
                view.clearFields();
            } else {
                view.showMessage("Invalid username, password, or role!");
            }
            
        } catch (Exception ex) {
            view.showMessage("Error: " + ex.getMessage());
        }
    }
    
    private void navigateToNextPage(String role) {
        // Close login window
        view.dispose();
        
        if (role.equals("Admin")) {
            // Open Admin Dashboard
            java.awt.EventQueue.invokeLater(() -> {
                // Open admin view
                datastructurecourcework.view.admin adminView = new datastructurecourcework.view.admin();
                adminView.setVisible(true);
            });
        } else if (role.equals("Customer")) {
            // Open Customer Dashboard
            java.awt.EventQueue.invokeLater(() -> {
                // Open customer view
                datastructurecourcework.view.customer customerView = new datastructurecourcework.view.customer();
                customerView.setVisible(true);
            });
        }
    }
}