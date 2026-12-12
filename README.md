# Resale Inventory Tracker

**Developer:** Benjamin Bruene  
**Assignment:** 15.3 Java Capstone Project  
**Language:** Java 21  
**Development Environment:** IntelliJ IDEA

## Project Description

The Resale Inventory Tracker is a Java console application that allows users to manage products purchased for resale. Users can add inventory, search for products, record sales, calculate profits, delete unsold items, and save inventory records to a CSV file.

I chose this project because I have experience buying and reselling computer hardware and other products. I wanted to build an application that applies the Java concepts learned throughout the semester to a practical problem that interests me.

## Features

- Add products with unique inventory IDs.
- Display all inventory items.
- Search inventory by product name.
- Record sales and update inventory status.
- Calculate individual and total profits.
- Save inventory to a CSV file.
- Automatically load saved inventory when the application starts.
- Delete unsold inventory items.
- Prevent duplicate inventory IDs.
- Prevent sold items from being sold again or deleted.
- Handle invalid numerical input and file exceptions.
- Track purchase and sale dates.

## Java Concepts Demonstrated

| Concept | Implementation |
|---|---|
| Classes and Objects | InventoryItem and InventoryManager classes |
| Encapsulation | Private fields and public getter methods |
| Constructors | Initialize inventory objects |
| Constructor Overloading | Create new items or restore saved items |
| Methods | Separate inventory operations into reusable methods |
| Conditionals | Validate input and check inventory status |
| Switch Statements | Process menu selections |
| Loops | Iterate through inventory and maintain the interactive menu |
| ArrayList | Store multiple inventory objects |
| Arrays | Separate CSV records into individual fields |
| Exception Handling | Handle invalid input and file operations |
| File I/O | Save and load inventory using CSV storage |
| String Processing | Search product names and process CSV data |
| Java Date API | Track purchase and sale dates using LocalDate |
| User Input | Collect information using Scanner |

## Project Structure

```text
ResaleInventoryTracker/
├── src/
│   ├── Main.java
│   ├── InventoryItem.java
│   └── InventoryManager.java
├── data/
│   └── inventory.csv
├── screenshots/
│   ├── Output1.png
│   ├── Output2.png
│   └── Output3.png
├── .gitignore
└── README.md
```

### Class Responsibilities

- **Main.java:** Handles the interactive menu, user input, and menu selections.
- **InventoryItem.java:** Represents an individual inventory item and manages its purchase information, sale information, status, and profit calculation.
- **InventoryManager.java:** Manages the inventory collection, searching, sales, deletion, financial summaries, and file storage.

## How to Run

### Requirements

- Java Development Kit (JDK) 21
- IntelliJ IDEA or a Java-compatible development environment

### Instructions

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Configure the project to use JDK 21.
4. Ensure the working directory is the project root and that `data/inventory.csv` exists.
5. Open `src/Main.java`.
6. Run the `main()` method.
7. Select an option from the interactive menu.

## Example Output

```text
================================
    RESALE INVENTORY TRACKER
================================
1. Add inventory item
2. Display inventory
3. Search inventory
4. Record sale
5. View profit summary
6. Save inventory
7. Delete inventory item
8. Exit
================================

Enter your choice:
5

Total Revenue: $8400.0 | Total Cost: $6700.0 | Total Profit: $1700.0
```

## Data Storage

Inventory records are stored in `data/inventory.csv`. Each record contains seven fields:

- Item ID
- Product name
- Purchase price
- Sale price
- Purchase date
- Sale date
- Sold status

Example CSV record:

```csv
1,RTX 3090,700.0,900.0,2026-12-11,2026-12-11,true
```

The application reads saved records when it starts and reconstructs inventory objects using an overloaded constructor.

Users must select option 6 to save inventory changes before exiting.

## Screenshots

### Inventory Display

![Inventory Display](screenshots/output1.png)

### Profit Summary and Input Validation

![Profit Summary](screenshots/output2.png)

### Adding and Saving Inventory

![Adding Inventory](screenshots/output3.png)

## Testing

The application was manually tested to verify the following functionality:

- Adding and displaying inventory items.
- Searching for products.
- Recording successful sales.
- Preventing duplicate IDs.
- Preventing duplicate sales.
- Calculating profits across multiple sold items.
- Recovering from invalid numerical input.
- Deleting unsold inventory.
- Preventing deletion of sold inventory.
- Saving and restoring inventory after restarting.
- Exiting the application successfully.

## Known Limitations

- Inventory changes must be saved manually before exiting.
- Product names cannot contain commas because of the CSV storage format.
- Product searches are case-sensitive.
- The application uses double values for financial calculations rather than a dedicated decimal accounting type.
- The application uses local CSV storage rather than a database.

## Future Improvements

- Automatic inventory saving.
- Automatic generation of unique inventory IDs.
- Case-insensitive product searching.
- Editing existing inventory records.
- Improved financial precision using BigDecimal.
- Database integration.
- A graphical user interface.

## Conclusion

This project demonstrates how multiple Java programming concepts can work together to create a functional application. Building the Resale Inventory Tracker helped me better understand object-oriented programming, method responsibilities, collections, file handling, exception handling, and debugging.

The project provides a practical foundation for a more advanced inventory management system while meeting the objectives of the Java capstone assignment.