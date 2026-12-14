# GD Vehicle Rental Management System

Two Java Swing desktop applications sharing one PostgreSQL database:

- **Customer app** (`CustomerMain`): browse available vehicles, choose rental dates, send a booking request, and check booking status/bills. No login required.
- **Admin app** (`Main`): manage vehicles, customers, and rentals, accept or reject customer requests, handle returns, and issue bills.

## How an order works

```text
Customer app                 PostgreSQL database          Admin app
choose vehicle + dates  -->  rental saved as Pending  --> shown on the Requests page
                                                          admin calls the customer
sees Active + bill      <--  rental Active, bill saved <-- Accept & Issue Bill
```

| Rental status | Meaning |
|---|---|
| Pending | Waiting for the admin to review and confirm with the customer |
| Active | Accepted. The bill is issued and the vehicle is Rented |
| Returned | The vehicle is back and Available |
| Rejected | The admin refused the request |

Only `Available` vehicles can be requested. Several customers may request the same vehicle,
but only one request can be accepted. The vehicle stays `Rented` until it is returned.

## Project structure

| Folder | Contents |
|---|---|
| `shared/` | Shared models and infrastructure: `Vehicle` hierarchy, `Customer`, `Rental`, `Bill`, `DataStorage`, `SqlStorage`, `MemoryStorage`, UI helpers |
| `admin/` | `Main`, `LoginGUI`, `RentalGUI`, `RentalManager` |
| `customer/` | `CustomerMain`, `CustomerGUI`, `BookingDialog`, `BookingManager`, `VehicleCard`, `DateRangePicker` |
| `database/` | SQL scripts to create tables, customer role permissions, and photo storage |
| `test/` | `TestRunner` (61 unit and integration checks without external test libraries) |
| `lib/` | PostgreSQL JDBC driver (`postgresql-42.7.15.jar`) and FlatLaf (`flatlaf-3.8.jar`) |
| `nbproject/` | NetBeans Ant project configuration (`Admin App`, `Customer App`, and `Tests` run configs) |

## OOP design

- **Abstraction & Inheritance**: `Vehicle` is an abstract base class extended by `Car`, `Van`, `Motorbike`, and `CargoVehicle`.
- **Polymorphism**: each vehicle subclass overrides `calculateRentalCost(int days)`, `getVehicleType()`, and `getDetails()`.
- **Encapsulation**: domain validation (Sri Lankan NIC format, phone numbers, rental date rules) is enforced inside `Customer`, `Rental`, and `Vehicle`.
- **Interfaces**: `DataStorage` separates business logic (`RentalManager`, `BookingManager`) from persistence (`SqlStorage` for PostgreSQL, `MemoryStorage` for in-memory demo/testing).
- **Method Overloading**: `RentalManager.searchVehicle` (by plate, or by brand and type) and `DataStorage.loadRentals` (all rentals, or filtered by customer NIC).

## Pricing in Sri Lankan rupees

| Vehicle | `calculateRentalCost(days)` |
|---|---|
| Car | daily rate x days, plus Rs. 1,000 per day with AC |
| Van | (daily rate + Rs. 2,000 insurance) x days |
| Motorbike | daily rate x days, 5% discount from 5 days |
| Cargo Vehicle | daily rate x days |

## Requirements

- JDK 17 or newer
- NetBeans (tested on Apache NetBeans 25) or Windows Command Prompt (`javac` / `java`)

## How to run

### Option 1: Apache NetBeans

1. Open NetBeans and go to **File -> Open Project...**, then select this folder (`vehicle-rental-java-oop-cw1`).
2. Run any entry point in one of two ways:
   - **Run File (`Shift + F6`)**: right-click [Main.java](admin/Main.java) (Admin), [CustomerMain.java](customer/CustomerMain.java) (Customer), or [TestRunner.java](test/TestRunner.java) (Tests) and choose **Run File**.
   - **Project Configuration**: right-click the project -> **Set Configuration** -> pick **Admin App**, **Customer App**, or **Tests**, then press **Run Project (`F6`)**.
3. You can also run the test suite via **Test (`Alt + F6`)**.

### Option 2: Batch scripts (Windows)

Double-click any of the launcher scripts in the project root:

- `run-admin.bat` — launches the Admin app
- `run-customer.bat` — launches the Customer app
- `run-tests.bat` — compiles all sources and runs `TestRunner`

### Default Admin login

- **Username**: `admin`
- **Password**: `1234`

## Database configuration

`db-admin.properties` and `db-customer.properties` are included in the project root so both apps connect directly to the shared PostgreSQL database.
If those files are removed, both applications automatically fall back to in-memory demo mode (`MemoryStorage`) with sample data.

To recreate the schema on a new PostgreSQL / Supabase database, run the scripts in `database/` in order:

1. `database/1_schema.sql`
2. `database/2_customer_login.sql`
3. `database/3_vehicle_photos.sql`

## Vehicle photos

In the Admin app, use **Choose photo...** in the Add Vehicle form, or select a vehicle and press **Change Photo**.
`PhotoFile` resizes images to 800 px width and stores them in the `vehicle_photos` table so the Customer app displays them. Vehicles without an uploaded photo show a drawn placeholder icon.
