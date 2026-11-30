# ENSF 480 Term Project

## Members

- Josh Yumul
- Tyler Birkbeck
- Li Tan
- Mustafa Abeidi

## About the project

A Java desktop app for our ENSF 480 term project. It uses JavaFX for the interface and SQLite to store flights, users, reservations, aircraft, and promotions.

You can search flights by origin, destination, date, and airline. Bookings include seat availability checks, credit card details, and a confirmation report.

## User roles

- **Customer:** Search flights, book or change their own reservations, cancel bookings, and view promotions.
- **Flight Agent:** Manage customer accounts and reservations, search flights, and manage promotions.
- **System Administrator:** Manage flights, aircraft, users, reservations, and promotions.

## How it's organized

The code is in `FlightReservationSystem/src/`:

- `main`: Starts the app.
- `view`: JavaFX screens and panels.
- `controller`: Connects the screens to the services through `MainController`.
- `service`: Handles app operations.
- `dao`: Reads and writes data in SQLite.
- `database`: Sets up the database and shares its connection through `DatabaseManager`.
- `model`: Holds the user, flight, aircraft, reservation, and promotion data.

The app follows MVC, with a Facade in `MainController` and a Singleton in `DatabaseManager`.

## How to run (Windows)

Install JDK 21 or later and Make. Make sure `java`, `javac`, and `make` are on your PATH.
 
Put `sqlite-jdbc-3.53.4.0.jar` and the `javafx-sdk-21.0.13` folder in `FlightReservationSystem/lib/`.

From the repo root, run these commands in PowerShell:

```powershell
cd FlightReservationSystem
make
.\run.ps1
```

On the first run, the app sets up `flight_reservation.db` and creates a default admin account:

- Username: `admin`
- Password: `admin123`
- Role: `System Administrator`

