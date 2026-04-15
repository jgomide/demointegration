package com.demointegration.model;

public class Part {
    private String serialNumber;
    private String manufacturer;
    private double price;
    private String vehicleType; // Car, Boat or Motorcycle
    
    public Part(String serialNumber, String manufacturer, double price, String vehicleType) {
        this.serialNumber = serialNumber;
        this.manufacturer = manufacturer;
        this.price = price;
        this.vehicleType = vehicleType;
    }

    // Getters

    public String getSerialNumber() {return serialNumber;}
    public String getManufacturer() {return manufacturer;}
    public double getPrice() {return price;}
    public String getVehicleType() {return vehicleType;}

    /**
     * Manual JSON conversion.      
     */
    public String toJson() {
        return String.format(
            "{\"serialNumber\": \"%s\", \"manufacturer\": \"%s\", \"price\": %.2f, \"vehicleType\": \"%s\"}",
            serialNumber, manufacturer, price, vehicleType
        );
    }

}
