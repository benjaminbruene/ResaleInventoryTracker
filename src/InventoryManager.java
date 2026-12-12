import java.time.LocalDate;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;

public class InventoryManager {
    private ArrayList<InventoryItem> inventory = new ArrayList<>();

    public void addItem(int id, String name, double purchasePrice) {
        for (InventoryItem inventoryItem : inventory) {
            if (id <= 0) {
                System.out.println("Invalid item ID");
                return;
            }

            if (name.isBlank() || name.contains(",")) {
                System.out.println("Invalid product name");
                return;
            }

            if (!Double.isFinite(purchasePrice) || purchasePrice < 0) {
                System.out.println("Invalid purchase price");
                return;
            }
            if (inventoryItem.getId() == id) {
                System.out.println("Item ID already exists");
                return;
            }
        }

        InventoryItem item = new InventoryItem(id, name, purchasePrice);
        inventory.add(item);
        System.out.println("Item successfully added");
    }

    public void searchInventory(String searchTerm) {
        for (InventoryItem inventoryItem : inventory) {
            if (inventoryItem.getName().contains(searchTerm)) {
                System.out.println("Match found");
                inventoryItem.displayItem();
            }
        }
    }

    public void displayProfitSummary() {
        double totalRevenue = 0.0;
        double totalCost = 0.0;
        double totalProfit = 0.0;

        for (InventoryItem inventoryItem : inventory) {
            if (inventoryItem.isSold()) {
                totalRevenue += inventoryItem.getSalePrice();
                totalCost += inventoryItem.getPurchasePrice();
                totalProfit += inventoryItem.calculateProfit();
            }
        }

        System.out.println("Total Revenue: $" + totalRevenue +
                " | Total Cost: $" + totalCost +
                " | Total Profit: $" + totalProfit);
    }

    public void sellItem(int id, double salePrice) {
        for (InventoryItem inventoryItem : inventory) {
            if (inventoryItem.getId() == id) {
                inventoryItem.recordSale(salePrice);
                return;
            }
        }
        System.out.println("Item not found");
    }

    public void displayInventory() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty");
            return;
        }
        for (InventoryItem inventoryItem : inventory) {
            inventoryItem.displayItem();
        }
    }

    public void saveInventory() {
        try (FileWriter writer = new FileWriter("data/inventory.csv")) {
            for (InventoryItem inventoryItem : inventory)
                writer.write(
                        inventoryItem.getId() + "," +
                                inventoryItem.getName() + "," +
                                inventoryItem.getPurchasePrice() + "," +
                                inventoryItem.getSalePrice() + "," +
                                inventoryItem.getPurchaseDate() + "," +
                                inventoryItem.getSaleDate() + "," +
                                inventoryItem.isSold() + "\n"
                );
        } catch (IOException e) {
            System.out.println("Error writing file: " + e);
            return;
        }
        System.out.println("Inventory successfully saved");
    }

    public void deleteItem(int id) {
        for (InventoryItem inventoryItem : inventory) {
            if (inventoryItem.getId() == id) {
                if (inventoryItem.isSold()) {
                    System.out.println("Cannot delete a sold item.");
                    return;
                }
                inventory.remove(inventoryItem);
                System.out.println("Item successfully deleted");
                return;
            }
        }
        System.out.println("Item doesnt exist");
    }

    public boolean loadInventory() {
        try (BufferedReader reader = new BufferedReader(new FileReader("data/inventory.csv"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                double purchasePrice = Double.parseDouble(parts[2]);
                double salePrice = Double.parseDouble(parts[3]);
                LocalDate purchaseDate = LocalDate.parse(parts[4]);
                LocalDate saleDate = null;
                if (!parts[5].equals("null")) {
                    saleDate = LocalDate.parse(parts[5]);
                }
                boolean sold = Boolean.parseBoolean(parts[6]);
                InventoryItem item = new InventoryItem(id, name, purchasePrice, salePrice, purchaseDate, saleDate, sold);
                inventory.add(item);
            }
        } catch (IOException | RuntimeException e) {
            System.out.println("Error loading inventory: " + e);
            return false;
        }
        return true;
    }
}