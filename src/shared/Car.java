package shared;

public class Car extends Vehicle {
    private static final long serialVersionUID = 1L;
    private int seats;
    private boolean hasAC;

    public Car(String numberPlate, String brand, String model, double dailyRate, double mileageKm,
            int engineCapacityCC, int manufacturedYear, int seats, boolean hasAC) {
        super(numberPlate, brand, model, dailyRate, mileageKm, engineCapacityCC, manufacturedYear);
        this.seats = seats;
        this.hasAC = hasAC;
    }

    @Override
    public String getVehicleType() {
        return "Car";
    }

    @Override
    public String getDetails() {
        return seats + " Seats, AC: " + (hasAC ? "Yes" : "No");
    }

    @Override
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
