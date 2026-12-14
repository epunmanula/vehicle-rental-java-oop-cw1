//Inheritance (extends Vehicle)
public class Car extends Vehicle {
    private int seats;
    private boolean hasAC;

    // Constructor: Car inherits Vehicle's constructor and adds its own attributes
    public Car(String numberPlate, String brand, String model, double dailyRate, double mileageKm,
            int engineCapacityCC, int manufacturedYear, int seats, boolean hasAC) {
        super(numberPlate, brand, model, dailyRate, mileageKm, engineCapacityCC, manufacturedYear);
        this.seats = seats;
        this.hasAC = hasAC;
    }

    public String getVehicleType() {
        return "Car";
    }

    public String getDetails() {
        return seats + " Seats, AC: " + (hasAC ? "Yes" : "No");
    }

    //polymorphism - overriding the abstract method from Vehicle class
    public double calculateRentalCost(int days) {
        double total = getDailyRate() * days;
        if (hasAC) {
            total = total + (1000.0 * days);
        }
        return total;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public boolean isHasAC() {
        return hasAC;
    }

    public void setHasAC(boolean hasAC) {
        this.hasAC = hasAC;
    }
}
