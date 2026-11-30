// Q6. File-Based Inventory CRUD - Tough
//
// Problem:
// Maintain inventory records in a text file, one record per line as id,name,quantity.
// Support ADD id name quantity, UPDATE id quantity, DELETE id, and SEARCH id.
// Reject duplicate IDs on ADD and missing IDs on UPDATE/DELETE/SEARCH.
// Rewrite the file safely after updates.
// Print Added, Updated, Deleted, id,name,quantity, Duplicate ID or Not Found as appropriate.
//
// Input: File path; Q operations; operation records
// Expected Output: One result per operation

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class Q06_FileInventoryCrud {
    static class Item {
        String id;
        String name;
        int quantity;

        Item(String id, String name, int quantity) {
            this.id = id;
            this.name = name;
            this.quantity = quantity;
        }

        String toCsv() {
            return id + "," + name + "," + quantity;
        }
    }

    private static Map<String, Item> loadInventory(File file) throws IOException {
        Map<String, Item> map = new LinkedHashMap<>();
        if (!file.exists()) {
            return map;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String trimmed = line.trim();
                if (trimmed.isEmpty()) {
                    continue;
                }
                String[] parts = trimmed.split(",", 3);
                if (parts.length == 3) {
                    map.put(parts[0], new Item(parts[0], parts[1], Integer.parseInt(parts[2])));
                }
            }
        }
        return map;
    }

    private static void saveInventory(File file, Map<String, Item> map) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, false))) {
            for (Item item : map.values()) {
                bw.write(item.toCsv());
                bw.newLine();
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String path = sc.next();
        int q = sc.nextInt();

        File file = new File(path);
        try {
            Map<String, Item> inventory = loadInventory(file);

            for (int i = 0; i < q; i++) {
                String op = sc.next();
                if ("ADD".equalsIgnoreCase(op)) {
                    String id = sc.next();
                    String name = sc.next();
                    int qty = sc.nextInt();
                    if (inventory.containsKey(id)) {
                        System.out.println("Duplicate ID");
                    } else {
                        inventory.put(id, new Item(id, name, qty));
                        saveInventory(file, inventory);
                        System.out.println("Added");
                    }
                } else if ("UPDATE".equalsIgnoreCase(op)) {
                    String id = sc.next();
                    int qty = sc.nextInt();
                    Item item = inventory.get(id);
                    if (item == null) {
                        System.out.println("Not Found");
                    } else {
                        item.quantity = qty;
                        saveInventory(file, inventory);
                        System.out.println("Updated");
                    }
                } else if ("DELETE".equalsIgnoreCase(op)) {
                    String id = sc.next();
                    if (!inventory.containsKey(id)) {
                        System.out.println("Not Found");
                    } else {
                        inventory.remove(id);
                        saveInventory(file, inventory);
                        System.out.println("Deleted");
                    }
                } else if ("SEARCH".equalsIgnoreCase(op)) {
                    String id = sc.next();
                    Item item = inventory.get(id);
                    if (item == null) {
                        System.out.println("Not Found");
                    } else {
                        System.out.println(item.toCsv());
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("File Error");
        }
    }
}

