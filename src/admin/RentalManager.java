package admin;

import shared.Customer;
import shared.DataStorage;
import shared.MemoryStorage;
import shared.PhotoFile;
import shared.Rental;
import shared.Vehicle;
import java.awt.image.BufferedImage;
import java.time.LocalDate;
import java.util.ArrayList;

public class RentalManager {
    private final DataStorage storage;
    private ArrayList<Vehicle> vehicles = new ArrayList<>();
    private ArrayList<Customer> customers = new ArrayList<>();
    private ArrayList<Rental> rentals = new ArrayList<>();

    public static class RentalData {
        private final ArrayList<Vehicle> vehicles;
        private final ArrayList<Customer> customers;
        private final ArrayList<Rental> rentals;

        private RentalData(DataStorage storage) {
            this.vehicles = storage.loadVehicles();
            this.customers = storage.loadCustomers();
            this.rentals = storage.loadRentals();
        }
    }

    public RentalManager(DataStorage storage) {
        this.storage = storage;
        reload();
    }

    public boolean isDemo() {
        return storage instanceof MemoryStorage;
    }

    public RentalData loadLatest() {
        return new RentalData(storage);
    }

    public void useData(RentalData data) {
        vehicles = data.vehicles;
        customers = data.customers;
        rentals = data.rentals;
    }

    private void reload() {
        useData(loadLatest());
    }

    public boolean addVehicle(Vehicle v) {
        if (searchVehicle(v.getNumberPlate()) != null) {
            return false;
        }
        storage.addVehicle(v);
        reload();
        return true;
    }

    public boolean saveVehiclePhoto(String numberPlate, byte[] photo) {
        Vehicle vehicle = searchVehicle(numberPlate);
        if (vehicle == null) {
            return false;
        }
        storage.savePhoto(vehicle.getNumberPlate(), photo);
        return true;
    }

    public BufferedImage getVehiclePhoto(String numberPlate) {
        return PhotoFile.read(storage.loadPhoto(numberPlate));
    }

    public ArrayList<Vehicle> getVehicles() {
        return vehicles;
    }

    public Vehicle searchVehicle(String vehicleId) {
        for (int i = 0; i < vehicles.size(); i++) {
            Vehicle v = vehicles.get(i);
            if (v.getNumberPlate().equalsIgnoreCase(vehicleId)) {
                return v;
            }
        }
        return null;
    }

    public ArrayList<Vehicle> searchVehicle(String brand, String type) {
        ArrayList<Vehicle> result = new ArrayList<>();
        for (int i = 0; i < vehicles.size(); i++) {
            Vehicle v = vehicles.get(i);
            if (v.getBrand().equalsIgnoreCase(brand) && v.getVehicleType().equalsIgnoreCase(type)) {
                result.add(v);
            }
        }
        return result;
    }

    public boolean deleteVehicle(String vehicleId) {
        Vehicle v = searchVehicle(vehicleId);
        if (v != null && v.getStatus().equals("Available") && !hasRentals(v)) {
            storage.deleteVehicle(v.getNumberPlate());
            reload();
            return true;
        }
        return false;
    }

    public boolean updateVehicleRate(String numberPlate, double newRate) {
        Vehicle vehicle = searchVehicle(numberPlate);
        if (vehicle != null && newRate > 0) {
            storage.updateVehicleRate(vehicle.getNumberPlate(), newRate);
            reload();
            return true;
        }
        return false;
    }

    public boolean updateVehicleMileage(String numberPlate, double mileage) {
        Vehicle vehicle = searchVehicle(numberPlate);
        if (vehicle != null && mileage >= 0) {
            storage.updateVehicleMileage(vehicle.getNumberPlate(), mileage);
            reload();
            return true;
        }
        return false;
    }

    public boolean setVehicleMaintenance(String numberPlate, boolean inMaintenance) {
        Vehicle vehicle = searchVehicle(numberPlate);
        if (vehicle == null || "Rented".equals(vehicle.getStatus())) {
            return false;
        }
        boolean changed = storage.updateVehicleStatus(vehicle.getNumberPlate(), vehicle.getStatus(),
                inMaintenance ? "Maintenance" : "Available");
        reload();
        return changed;
    }

    public boolean addCustomer(Customer c) {
        if (searchCustomer(c.getNIC()) != null) {
            return false;
        }
        storage.addCustomer(c);
        reload();
        return true;
    }

    public ArrayList<Customer> getCustomers() {
        return customers;
    }

    public Customer searchCustomer(String customerId) {
        for (int i = 0; i < customers.size(); i++) {
            Customer c = customers.get(i);
            if (c.getNIC().equalsIgnoreCase(customerId)) {
                return c;
            }
        }
        return null;
    }

    public boolean deleteCustomer(String customerId) {
        Customer c = searchCustomer(customerId);
        if (c == null) {
            return false;
        }
        for (int i = 0; i < rentals.size(); i++) {
            Rental r = rentals.get(i);
            if (r.getCustomer().getNIC().equalsIgnoreCase(customerId)) {
                return false;
            }
        }
        storage.deleteCustomer(c.getNIC());
        reload();
        return true;
    }

    public boolean updateCustomerPhone(String nic, String newPhone) {
        Customer customer = searchCustomer(nic);
        if (customer != null && newPhone != null && !newPhone.trim().isEmpty()) {
            customer.setPhone(newPhone.trim());
            storage.updateCustomerPhone(customer.getNIC(), newPhone.trim());
            reload();
            return true;
        }
        return false;
    }

    public Rental rentVehicle(String vehicleId, String customerId, int days) {
        Vehicle v = searchVehicle(vehicleId);
        Customer c = searchCustomer(customerId);

        if (v == null || c == null || days <= 0) {
            return null;
        }
        if (!v.getStatus().equals("Available")) {
            return null;
        }

        Rental rental = new Rental(storage.nextRentalId(), v, c, days);
        boolean saved = storage.addRental(rental);
        reload();
        return saved ? rental : null;
    }

    public Rental acceptRental(String rentalId) {
        Rental rental = searchRental(rentalId);
        if (rental == null || !rental.getStatus().equals("Pending")) {
            return null;
        }
        boolean accepted = storage.acceptRental(rental);
        if (accepted) {
            rental.accept(LocalDate.now());
        }
        reload();
        return accepted ? rental : null;
    }

    public boolean rejectRental(String rentalId) {
        Rental rental = searchRental(rentalId);
        if (rental == null || !rental.getStatus().equals("Pending")) {
            return false;
        }
        boolean rejected = storage.rejectRental(rental);
        if (rejected) {
            rental.setStatus("Rejected");
        }
        reload();
        return rejected;
    }

    public boolean returnVehicle(String rentalId) {
        Rental rental = searchRental(rentalId);
        if (rental == null || !rental.getStatus().equals("Active")) {
            return false;
        }
        boolean returned = storage.returnRental(rental);
        if (returned) {
            rental.setStatus("Returned");
        }
        reload();
        return returned;
    }

    public Rental searchRental(String rentalId) {
        for (int i = 0; i < rentals.size(); i++) {
            if (rentals.get(i).getRentalId().equalsIgnoreCase(rentalId)) {
                return rentals.get(i);
            }
        }
        return null;
    }

    private boolean hasRentals(Vehicle vehicle) {
        for (int i = 0; i < rentals.size(); i++) {
            if (rentals.get(i).getVehicle().getNumberPlate().equals(vehicle.getNumberPlate())) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<Rental> getRentals() {
        return rentals;
    }

    public double getTotalRentalEarnings() {
        double total = 0.0;
        for (int i = 0; i < rentals.size(); i++) {
            if (rentals.get(i).getBill() != null) {
                total += rentals.get(i).getBill().getTotalCost();
            }
        }
        return total;
    }
}
