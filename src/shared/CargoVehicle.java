package shared;

public class CargoVehicle extends Vehicle {
    private static final long serialVersionUID = 1L;
    private double cargoCapacityKg;

    public CargoVehicle(String numberPlate, String brand, String model, double dailyRate, double mileageKm,
            int engineCapacityCC, int manufacturedYear, double cargoCapacityKg) {
        super(numberPlate, brand, model, dailyRate, mileageKm, engineCapacityCC, manufacturedYear);
        this.cargoCapacityKg = cargoCapacityKg;
    }

    @Override
    public String getVehicleType() {
        return "Cargo Vehicle";
    }

    @Override
    public String getDetails() {
        return "Cargo capacity: " + cargoCapacityKg + " kg";
    }

    @Override
    public double calculateRentalCost(int days) {
        return getDailyRate() * days;
    }

    public double getCargoCapacityKg() {
        return cargoCapacityKg;
    }

    public void setCargoCapacityKg(double cargoCapacityKg) {
        this.cargoCapacityKg = cargoCapacityKg;
    }
}
