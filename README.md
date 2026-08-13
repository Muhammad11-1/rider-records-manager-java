# RiderHub — Food Delivery Rider Management

RiderHub is a Java Swing desktop application created for **COMP228 Lab 1**. It provides a simple interface for maintaining food-delivery rider profiles and saves the information in an Excel workbook.

## What it does

The application lets users:

- Add a rider with an ID, name, delivery area, vehicle type, and total deliveries.
- Validate required fields and ensure rider IDs and delivery counts are non-negative whole numbers.
- Prevent duplicate rider IDs.
- View all saved riders in a table.
- Edit or delete an existing rider record.
- Store changes in `RiderRecords.xlsx` in the project folder.

The workbook is read and written directly by the application, so no external Excel or Java library is required.

## Requirements

- Java Development Kit (JDK) 8 or later
- Eclipse IDE (recommended)

## Run the application

### Eclipse

1. Import the project into Eclipse.
2. Open `src/com/lab1/riders/RidersApp.java`.
3. Choose **Run As → Java Application**.

### Command line

From the project folder, compile and run:

```powershell
javac -d bin src/com/lab1/riders/*.java
java -cp bin com.lab1.riders.RidersApp
```

## Project structure

```text
src/com/lab1/riders/
├── Riders.java       # Rider data model
└── RidersApp.java    # Swing interface and Excel workbook handling
RiderRecords.xlsx     # Saved rider records
```

## Author

Muhammad Shahzaib
