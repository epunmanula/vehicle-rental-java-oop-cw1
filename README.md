# GD Vehicle Rental Management System

Two Java Swing desktop apps that share one online SQL database:

- **Customer app**: browse available vehicles, choose dates and send a rental request. No login.
- **Admin app**: manage vehicles, customers and rentals, accept requests and issue bills.

## How an order works

```text
Customer app                 Online database              Admin app
choose vehicle + dates  -->  rental saved as Pending  --> shown on the Requests page
                                                          admin calls the customer
sees Accepted + bill    <--  rental Active, bill saved <- Accept & Issue Bill
```

| Rental status | Meaning |
|---|---|
| Pending | Waiting for the admin to call the customer |
| Active | Accepted. The bill is issued and the vehicle is Rented |
| Returned | The vehicle is back and Available |
| Rejected | The admin refused the request |

Only Available vehicles can be requested. Several customers may request the same vehicle,
but only one request can be accepted. The vehicle then stays Rented until it is returned.

## Project structure

| Folder | Contents |
|---|---|
| `shared/` | Classes used by both apps: the vehicle classes, `Customer`, `Rental`, `Bill`, storage, shared UI |
| `admin/` | `Main`, `LoginGUI`, `RentalGUI`, `RentalManager` |
| `customer/` | `CustomerMain`, `CustomerGUI`, `BookingDialog`, `BookingManager`, `VehicleCard`, `DateRangePicker` |
| `database/` | SQL scripts that create the database |
| `test/` | `TestRunner`, tests without extra libraries |
| `lib/` | PostgreSQL JDBC driver and the FlatLaf look and feel |

## Set up the database (once)

1. Create a free project at supabase.com and keep the database password safe.
2. In **SQL Editor**, run `database/1_schema.sql`.
3. In **SQL Editor**, paste `database/2_customer_login.sql`, change the password there, and run it.
4. In **SQL Editor**, run `database/3_vehicle_photos.sql`. To add sample vehicles and customers, also run `database/4_sample_data.sql`.
5. Press **Connect** and find the **Session pooler** details (host, port 5432, user `postgres.<project ref>`).
6. Copy `db-admin.properties.example` to `db-admin.properties` and fill it in.
7. Copy `db-customer.properties.example` to `db-customer.properties` and fill it in with the `customer_app` login.

The two `.properties` files contain passwords. Git ignores them. Never share them or put them in the submission.
Without these files the apps start in demo mode: sample data, nothing saved, and the two apps are not connected.

## Run

Double-click `run-admin.bat`, `run-customer.bat` or `run-tests.bat`, or run `Main` / `CustomerMain` in the IDE.
JDK 17 or newer is required. Admin login: `admin` / `1234`.

## Vehicle photos

In the admin app, use **Choose photo...** in the Add Vehicle form, or select a vehicle and press **Change Photo**.
The photo of the selected vehicle is shown below the table.
`PhotoFile` shrinks the picture to 800 pixels and it is saved in the `vehicle_photos` table, so every customer
app can show it. A vehicle without a photo shows a drawing.

## Pricing in Sri Lankan rupees (polymorphism)

| Vehicle | `calculateRentalCost(days)` |
|---|---|
| Car | daily rate x days, plus Rs. 1,000 per day with AC |
| Van | (daily rate + Rs. 2,000 insurance) x days |
| Motorbike | daily rate x days, 5% discount from 5 days |
| Cargo Vehicle | daily rate x days |

## Class diagram

```mermaid
classDiagram
    class Vehicle {
        <<abstract>>
        +calculateRentalCost(days)* double
        +getVehicleType()* String
        +getDetails()* String
    }
    class DataStorage {
        <<interface>>
    }
    Vehicle <|-- Car
    Vehicle <|-- Van
    Vehicle <|-- Motorbike
    Vehicle <|-- CargoVehicle
    Rental o-- Vehicle : aggregation
    Rental o-- Customer : aggregation
    Rental *-- Bill : composition
    DataStorage <|.. SqlStorage
    DataStorage <|.. MemoryStorage
    RentalManager --> DataStorage
    BookingManager --> DataStorage
    RentalGUI --> RentalManager
    CustomerGUI --> BookingManager
```

## ER diagram

```mermaid
erDiagram
    VEHICLES ||--o{ RENTALS : "is rented in"
    CUSTOMERS ||--o{ RENTALS : places
    RENTALS ||--o| BILLS : has
    VEHICLES ||--o| VEHICLE_PHOTOS : shows
    VEHICLES {
        varchar number_plate PK
        varchar type
        varchar brand
        varchar model
        numeric daily_rate
        numeric mileage_km
        int engine_cc
        int manufactured_year
        varchar status
        int seats
        numeric cargo_capacity_kg
        boolean has_ac
    }
    CUSTOMERS {
        varchar nic PK
        varchar name
        varchar phone
        varchar license_no
    }
    RENTALS {
        varchar rental_id PK
        varchar number_plate FK
        varchar nic FK
        date start_date
        date end_date
        numeric base_cost
        numeric total_cost
        varchar status
        timestamptz created_at
    }
    BILLS {
        varchar bill_no PK
        varchar rental_id FK
        date issued_on
        numeric amount
    }
    VEHICLE_PHOTOS {
        varchar number_plate PK
        bytea photo
    }
```
