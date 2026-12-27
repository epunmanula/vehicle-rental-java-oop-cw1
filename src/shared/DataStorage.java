package shared;

import java.util.ArrayList;
import java.util.HashMap;

public interface DataStorage {

    ArrayList<Vehicle> loadVehicles();
    void addVehicle(Vehicle vehicle);
    void updateVehicleRate(String numberPlate, double dailyRate);
    void updateVehicleMileage(String numberPlate, double mileageKm);

    boolean updateVehicleStatus(String numberPlate, String oldStatus, String newStatus);
    void deleteVehicle(String numberPlate);

    void savePhoto(String numberPlate, byte[] photo);

    byte[] loadPhoto(String numberPlate);

    HashMap<String, byte[]> loadPhotos();


    ArrayList<Customer> loadCustomers();
    Customer findCustomer(String nic);
    void addCustomer(Customer customer);
    void updateCustomerPhone(String nic, String phone);
    void deleteCustomer(String nic);


    String nextRentalId();
    ArrayList<Rental> loadRentals();
    ArrayList<Rental> loadRentals(String nic);
    
    boolean addRental(Rental rental);

    boolean acceptRental(Rental rental);
    boolean rejectRental(Rental rental);

    boolean returnRental(Rental rental);
}
