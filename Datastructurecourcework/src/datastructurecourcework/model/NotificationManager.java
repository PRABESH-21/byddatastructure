/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datastructurecourcework.model;

import java.util.LinkedList;
import java.util.Queue;

public class NotificationManager {
    private static NotificationManager instance;
    private Queue<String> activities;
    private static final int MAX_ACTIVITIES = 20;
    
    private NotificationManager() {
        activities = new LinkedList<>();
    }
    
    // Singleton pattern - ensures only one instance exists
    public static NotificationManager getInstance() {
        if (instance == null) {
            instance = new NotificationManager();
        }
        return instance;
    }
    
    // Add a new activity
    public void addActivity(String activity) {
        activities.add(activity);
        // Keep only last 20 activities
        while (activities.size() > MAX_ACTIVITIES) {
            activities.poll();
        }
    }
    
    // Get all activities
    public Queue<String> getAllActivities() {
        return new LinkedList<>(activities);
    }
    
    // Clear all activities
    public void clearActivities() {
        activities.clear();
    }
}