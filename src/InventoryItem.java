import java.time.LocalDate;

public class InventoryItem {
    //Private fields
    private int id;
    private String name;
    private double purchasePrice;
    private double salePrice;
    private LocalDate purchaseDate;
    private LocalDate saleDate;
    private boolean sold;

    public InventoryItem(int id, String name, double purchasePrice) {
        this.id = id;
        this.name = name;
        this.purchasePrice = purchasePrice;
        this.salePrice = 0.0;
        this.purchaseDate = LocalDate.now();
        this.saleDate = null;
        this.sold = false;
    }

    public InventoryItem(int id, String name, double purchasePrice, double salePrice, LocalDate purchaseDate, LocalDate saleDate, boolean sold){
        this.id = id;
        this.name = name;
        this.purchasePrice = purchasePrice;
        this.salePrice = salePrice;
        this.purchaseDate = purchaseDate;
        this.saleDate = saleDate;
        this.sold = sold;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public double getSalePrice() {
        return salePrice;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public LocalDate getSaleDate(){
        return saleDate;
    }

    public boolean isSold() {
        return sold;
    }

    public void recordSale(double salePrice) {
        //1. Check whether the item has already been sold.
        //2. Assign the supplied sale price to this.salePrice.
        //3. Set saleDate to the current date.
        //4. Change sold to true.
        if (sold) {
            System.out.println("The item has already been sold");
            return;
        }
        if (!Double.isFinite(salePrice) || salePrice < 0) {
            System.out.println("Invalid sale price");
            return;
        }
        this.salePrice = salePrice;
        this.saleDate = LocalDate.now();
        this.sold = true;
        }

    public void displayItem() {
        //- Print the ID, name, purchase price, and purchase date.
        //- Use an if statement to check whether the item is sold.
        //- If sold, display the sale price and profit.
        //- Otherwise, display Status: In Stock.
        System.out.printf(
                "ID: %d | Product: %s | Purchase Price: $%.2f | Date: %s%n",
                id, name, purchasePrice, purchaseDate
        );
        if (sold) {
            System.out.println("Status: Sold");
            System.out.printf(
                    "Sale Price: $%.2f | Profit: $%.2f%n",
                    salePrice, calculateProfit()
            );
        } else {
            System.out.println("Status: In Stock");
        }

    }

    public double calculateProfit() {
        //- If the item has not been sold, return 0.0.
        //- Otherwise, return the sale price minus the purchase price.
        //- if statement, a subtraction operation, and return.
        if (!sold){
            return 0.0;
        }
        else{
            return salePrice - purchasePrice;
        }
    }
}

//1. What is this method responsible for?
//2. What information do I already have access to?
//3. What information do I need to pass in?
//4. Does the method need to return anything?