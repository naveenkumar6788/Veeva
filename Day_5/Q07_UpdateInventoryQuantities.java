// Q7. Update Inventory Quantities - Moderate
//
// Problem:
// Use a HashMap to store product names and quantities.
// Read N initial products, then Q updates containing product name and signed quantity change.
// Update existing products; if a product is absent, create it only for a positive change.
// Ignore updates that would make quantity negative. Print final inventory alphabetically by product name.
//
// Input: N product/quantity pairs; Q updates
// Expected Output: Product quantity lines alphabetically
//
// Test Cases:
// Input:
// 2
// Pen 10
// Book 5
// 3
// Pen -3
// Book -8
// Pencil 4
// Output:
// Book 5
// Pen 7
// Pencil 4
//
// Input:
// 1
// Eraser 2
// 1
// Eraser -2
// Output:
// Eraser 0

import java.util.*;

public class Q07_UpdateInventoryQuantities {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Map<String, Integer> inventory = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String product = sc.next();
            int qty = sc.nextInt();
            inventory.put(product, qty);
        }

        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            String product = sc.next();
            int delta = sc.nextInt();

            if (inventory.containsKey(product)) {
                int updated = inventory.get(product) + delta;
                if (updated >= 0) {
                    inventory.put(product, updated);
                }
            } else if (delta > 0) {
                inventory.put(product, delta);
            }
        }

        List<String> names = new ArrayList<>(inventory.keySet());
        Collections.sort(names);
        for (String name : names) {
            System.out.println(name + " " + inventory.get(name));
        }
    }
}

