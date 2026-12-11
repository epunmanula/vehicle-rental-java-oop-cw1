public class Vehicle {
    private String vehicleId;
    private String brand;
    private String model;
    private double dailyRate;
    private String status; 

    public Vehicle(String vehicleId, String brand, String model, double dailyRate) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.dailyRate = dailyRate;
        this.status = "Available";
    }