import java.util.Scanner;
import java.sql.*;
import java.io.*;
import java.util.Date;

public class CafeBillingSystem {

    // ================= FOOD DATA =================

    static String[] foodNames = {
            "Coffee", "Tea", "Sandwich", "Pizza",
            "Burger", "French Fries", "Pasta", "Ice Cream",
            "Cold Coffee", "Momos", "Noodles", "Cake",
            "Dosa", "Paneer Tikka", "Milkshake", "Cupcake"
    };

    static int[] foodPrices = {
            20, 10, 60, 150,
            65, 50, 80, 30,
            50, 80, 100, 250,
            70, 90, 55, 40
    };

    static int[] quantities = new int[16];

    static Scanner sc = new Scanner(System.in);

    static String lastBill = "";
   static double dailyTotal = 0;

    // ================= MAIN METHOD =================

    public static void main(String[] args) {

        login();

        menu();
    }

    // ================= DATABASE CONNECTION =================

    static Connection connectDB() {

    Connection con = null;

    try {

        Class.forName(
                "net.ucanaccess.jdbc.UcanaccessDriver"
        );

        String url =
                "jdbc:ucanaccess://database/CafeDB.accdb";

        con =
                DriverManager.getConnection(url);

        System.out.println(
                "Database Connected Successfully!"
        );

    }

    catch (Exception e) {

        System.out.println(
                "Database Connection Failed"
        );

        e.printStackTrace();
    }

    return con;
}

    // ================= LOGIN SYSTEM =================

    static void login() {

        String username, password;

        while (true) {

            System.out.println("\n==============================");
            System.out.println("    BREWBERRY CAFE LOGIN");
            System.out.println("==============================");

            System.out.print("Enter Username: ");
            username = sc.next();

            System.out.print("Enter Password: ");
            password = sc.next();

            if (username.equals("Brewberry")
                    && password.equals("2216")) {

                System.out.println(
                        "\nLogin Successful!!"
                );

                break;

            }

            else {

                System.out.println(
                        "Invalid Username or Password"
                );
            }
        }
    }

    // ================= MENU =================

    static void menu() {

        int choice;

        do {

            System.out.println("\n==============================");
            System.out.println("    BREWBERRY CAFE MENU");
            System.out.println("==============================");

            System.out.println("1. Show Menu");
            System.out.println("2. Add Item");
            System.out.println("3. Generate Bill");
            System.out.println("4. Save Bill");
            System.out.println("5. Bill History");
           System.out.println("6. Show Daily Sales");
            System.out.println("7. Clear Cart");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    showMenu();
                    break;

                case 2:
                    addItem();
                    break;

                case 3:
                    generateBill();
                    break;

                case 4:
                    saveBill();
                    break;

                case 5:
                    billHistory();
                    break;
               case 6:
                    showDailySales();
                    break;
                case 7:
                    clearCart();
                    break;

                case 8:
                    System.out.println(
                            "Thank You! Visit Again!"
                    );
                    break;

                default:
                    System.out.println(
                            "Invalid Choice!"
                    );
            }

        } while (choice != 8);
    }

    // ================= SHOW MENU =================

    static void showMenu() {

        System.out.println(
                "\n---------- MENU ----------"
        );

        for (int i = 0; i < foodNames.length; i++) {

            System.out.println(
                    (i + 1) + ". "
                            + foodNames[i]
                            + " - Rs "
                            + foodPrices[i]
            );
        }
    }

    // ================= ADD ITEM =================

    static void addItem() {

        showMenu();

        System.out.print(
                "\nEnter Item Number: "
        );

        int item = sc.nextInt();

        if (item < 1 || item > 16) {

            System.out.println(
                    "Invalid Item"
            );

            return;
        }

        System.out.print(
                "Enter Quantity: "
        );

        int qty = sc.nextInt();

        if (qty <= 0) {

            System.out.println(
                    "Invalid Quantity"
            );

            return;
        }

        quantities[item - 1] += qty;

        System.out.println(
                qty + " "
                        + foodNames[item - 1]
                        + " Added Successfully"
        );
    }

    // ================= GENERATE BILL =================

    static void generateBill() {

        double total = 0;

        StringBuilder bill =
                new StringBuilder();

        bill.append(
                "\n====================================\n"
        );

        bill.append(
                "       BREWBERRY CAFE BILL\n"
        );

        bill.append(
                "====================================\n"
        );

        System.out.println(
                "\n===================================="
        );

        System.out.println(
                "       BREWBERRY CAFE BILL"
        );

        System.out.println(
                "===================================="
        );

        System.out.printf(
                "%-15s %-10s %-10s\n",
                "Item",
                "Qty",
                "Amount"
        );

        System.out.println(
                "------------------------------------"
        );

        bill.append(
                String.format(
                        "%-15s %-10s %-10s\n",
                        "Item",
                        "Qty",
                        "Amount"
                )
        );

        for (int i = 0;
             i < foodNames.length;
             i++) {

            if (quantities[i] > 0) {

                double amount =
                        quantities[i]
                                * foodPrices[i];

                total += amount;

                System.out.printf(
                        "%-15s %-10d %-10.2f\n",
                        foodNames[i],
                        quantities[i],
                        amount
                );

                bill.append(
                        String.format(
                                "%-15s %-10d %-10.2f\n",
                                foodNames[i],
                                quantities[i],
                                amount
                        )
                );
            }
        }

        double gst = total * 0.05;

        double grandTotal =
                total + gst;

        System.out.println(
                "------------------------------------"
        );

        System.out.printf(
                "%-20s %.2f\n",
                "Subtotal:",
                total
        );

        System.out.printf(
                "%-20s %.2f\n",
                "GST (5%):",
                gst
        );

        System.out.println(
                "------------------------------------"
        );

        System.out.printf(
                "%-20s %.2f\n",
                "Grand Total:",
                grandTotal
        );

        System.out.println(
                "===================================="
        );

        bill.append(
                "\nGrand Total: "
                        + grandTotal
        );

        lastBill = bill.toString();

     dailyTotal += grandTotal;
    saveDailySales();
      saveToFile(grandTotal);
    }

    // ================= SAVE BILL =================

   static void saveBill() {

    if (lastBill.equals("")) {
        System.out.println("Generate Bill First");
        return;
    }

    try {
        Connection con = connectDB();

        String query =
                "INSERT INTO history (bill_text, total_amount) VALUES (?, ?)";

        PreparedStatement ps =
                con.prepareStatement(query);

        StringBuilder itemsOnly = new StringBuilder();

        for (int i = 0; i < foodNames.length; i++) {
            if (quantities[i] > 0) {
                itemsOnly.append(foodNames[i])
                         .append(" x")
                         .append(quantities[i])
                         .append(", ");
            }
        }

        String finalItems = itemsOnly.toString();

        if (finalItems.endsWith(", ")) {
            finalItems = finalItems.substring(0, finalItems.length() - 2);
        }

        ps.setString(1, finalItems);
        ps.setDouble(2, dailyTotal);

        ps.executeUpdate();

        System.out.println("Bill Saved Successfully");

        con.close();

    } catch (Exception e) {
        System.out.println("Save Error: " + e.getMessage());
    }
}

    // ================= BILL HISTORY =================

    static void billHistory() {

    try {

        Connection con = connectDB();

        String query = "SELECT * FROM history";

        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n========== BILL HISTORY ==========");

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.println("\nID: " + rs.getInt("id"));

            System.out.println("Items: " + rs.getString("bill_text"));

            System.out.println("Total: " + rs.getDouble("total_amount"));

            System.out.println("----------------------------------");
        }

        if (!found) {
            System.out.println("No bills found.");
        }

        con.close();

    } catch (Exception e) {
        System.out.println("History Error: " + e.getMessage());
    }
}

    // ================= CLEAR CART =================

    static void clearCart() {

        for (int i = 0;
             i < quantities.length;
             i++) {

            quantities[i] = 0;
        }

        System.out.println(
                "Cart Cleared Successfully"
        );
    }
    static void saveToFile(double grandTotal) {

    try {

        FileWriter fw = new FileWriter("sales.txt", true);

        Date d = new Date();

        StringBuilder items = new StringBuilder();

        for (int i = 0; i < foodNames.length; i++) {
            if (quantities[i] > 0) {
                items.append(foodNames[i])
                     .append(" x")
                     .append(quantities[i])
                     .append(", ");
            }
        }

        if (items.length() > 2)
            items.setLength(items.length() - 2);

        fw.write("\nDate: " + d);
        fw.write("\nItems: " + items);
        fw.write("\nTotal: Rs " + grandTotal);
        fw.write("\n--------------------------\n");

        fw.close();

    } catch (IOException e) {
        System.out.println("File Save Error");
    }
}

static void saveDailySales() {

    try {

        FileWriter fw = new FileWriter("daily_sales.txt", true);

        fw.write("TOTAL SALES UPDATED\n");
        fw.write("------------------------\n");
        fw.write("Total Amount: Rs " + dailyTotal + "\n");
        fw.write("------------------------\n\n");

        fw.close();

    } catch (IOException e) {
        System.out.println("Error saving daily sales");
    }
}
static void showDailySales() {

    try {

        BufferedReader br =
                new BufferedReader(new FileReader("daily_sales.txt"));

        String line;

        System.out.println("\n===== DAILY SALES =====");

        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();

    } catch (IOException e) {
        System.out.println("No sales yet today");
    }
}
}