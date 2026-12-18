// Author: Muhammad Shahzaib
// COMP228 - Lab 1


package com.lab1.riders;
  

public class Riders {
 
    // Instance variables private
    private int riderId;
    private String riderName;
    private String deliveryArea;
    private String vehicleType;
    private int totalDeliveries;
 
 
    
    public Riders() {
    }
 
    // Constructor with 1 argument
    public Riders(int riderId) {
        this.riderId = riderId;
    }
 
    // Constructor with 2 arguments 
    public Riders(int riderId, String riderName) {
        this.riderId   = riderId;
        this.riderName = riderName;
    }
 
    // Constructor with 3 arguments 
    public Riders(int riderId, String riderName, String deliveryArea) {
        this.riderId      = riderId;
        this.riderName    = riderName;
        this.deliveryArea = deliveryArea;
    }
 
    // Constructor with 4 arguments
    public Riders(int riderId, String riderName, String deliveryArea, String vehicleType) {
        this.riderId      = riderId;
        this.riderName    = riderName;
        this.deliveryArea = deliveryArea;
        this.vehicleType  = vehicleType;
    }
 
    // Constructor with 5 arguments
    public Riders(int riderId, String riderName, String deliveryArea,
                  String vehicleType, int totalDeliveries) {
        this.riderId         = riderId;
        this.riderName       = riderName;
        this.deliveryArea    = deliveryArea;
        this.vehicleType     = vehicleType;
        this.totalDeliveries = totalDeliveries;
    }
 
 
    // Setters
 
    public void setRiderId(int riderId) {
        this.riderId = riderId;
    }
 
    public void setRiderName(String riderName) {
        this.riderName = riderName;
    }
 
    public void setDeliveryArea(String deliveryArea) {
        this.deliveryArea = deliveryArea;
    }
 
    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }
 
    public void setTotalDeliveries(int totalDeliveries) {
        this.totalDeliveries = totalDeliveries;
    }
 
    // This setter updates all instance variables at once
    public void setAllValues(int riderId, String riderName, String deliveryArea,
                             String vehicleType, int totalDeliveries) {
        this.riderId         = riderId;
        this.riderName       = riderName;
        this.deliveryArea    = deliveryArea;
        this.vehicleType     = vehicleType;
        this.totalDeliveries = totalDeliveries;
    }
 
 
 
    public int getRiderId() {
        return riderId;
    }
 
    public String getRiderName() {
        return riderName;
    }
 
    public String getDeliveryArea() {
        return deliveryArea;
    }
 
    public String getVehicleType() {
        return vehicleType;
    }
 
    public int getTotalDeliveries() {
        return totalDeliveries;
    }
 
}
