package customer;

import shared.Customer;
import shared.DataStorage;
import shared.MemoryStorage;
import shared.PhotoFile;
import shared.Rental;
import shared.StorageException;
import shared.Vehicle;
import java.awt.image.BufferedImage;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;


public class BookingManager {
    private final DataStorage storage;

    public BookingManager(DataStorage storage) {
        this.storage = storage;
    }

    public boolean isDemo() {
        return storage instanceof MemoryStorage;
    }

    public ArrayList<Vehicle> getAvailableVehicles() {
        ArrayList<Vehicle> result = new ArrayList<>();
        for (Vehicle vehicle : storage.loadVehicles()) {
            if (vehicle.getStatus().equals("Available")) {
                result.add(vehicle);
            }
        }
        return result;
    }

   
    public HashMap<String, BufferedImage> getPhotos() {
        HashMap<String, BufferedImage> result = new HashMap<>();
        try {
            HashMap<String, byte[]> saved = storage.loadPhotos();
            for (String numberPlate : saved.keySet()) {
                result.put(numberPlate, PhotoFile.read(saved.get(numberPlate)));
            }
        } catch (StorageException ex) {
            
        }
        return result;
    }


    public Rental requestRental(Vehicle chosen, String nic, String name, String phone, String licenseNo,
            LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Choose a start date and a return date on the calendar.");
        }
        if (startDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("The start date cannot be in the past.");
        }
        if (nic.isEmpty() || name.isEmpty() || phone.isEmpty() || licenseNo.isEmpty()) {
            throw new IllegalArgumentException("Please fill in all your details.");
        }
        if (phone.length() < 9 || phone.length() > 15) {
            throw new IllegalArgumentException("Enter a phone number we can call, for example 0771234567.");
        }
        Customer customer = new Customer(nic, name, phone, licenseNo);

       
        Vehicle vehicle = null;
        for (Vehicle available : getAvailableVehicles()) {
            if (available.getNumberPlate().equals(chosen.getNumberPlate())) {
                vehicle = available;
            }
        }
        if (vehicle == null) {
            throw new IllegalArgumentException("Sorry, this vehicle has just been taken. Please choose another one.");
        }
        int days = Rental.countDays(startDate, endDate);
        if (vehicle.calculateRentalCost(days) != chosen.calculateRentalCost(days)) {
            throw new IllegalArgumentException("The price of this vehicle has changed. Please select it again.");
        }

        Customer existing = storage.findCustomer(customer.getNIC());
        if (existing == null) {
            storage.addCustomer(customer);
        } else if (existing.getPhone().equals(phone)) {
            customer = existing;
        } else {
            throw new IllegalArgumentException(
                    "This NIC is registered with a different phone number. Please use that number or call us.");
        }

        Rental rental = new Rental(storage.nextRentalId(), vehicle, customer, startDate, endDate);
        storage.addRental(rental);
        return rental;
    }

    
    public ArrayList<Rental> findMyRentals(String nic, String phone) {
        Customer customer = storage.findCustomer(nic);
        if (customer == null || !customer.getPhone().equals(phone)) {
            throw new IllegalArgumentException("No rentals found for that NIC and phone number.");
        }
        return storage.loadRentals(nic);
    }
}
