import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;
import java.util.Vector;
import java.text.SimpleDateFormat;
import java.util.Date;
public class CafeBillGenerator {

    public static void main(String[] args) {

        new LoginPage();
    }
}

// ================= LOGIN PAGE =================

class LoginPage extends JFrame
        implements ActionListener {

    JTextField usernameField;

    JPasswordField passwordField;

    JButton loginButton;
    JButton clearButton;

    public LoginPage() {

    setTitle("Cafe Login");

    setExtendedState(JFrame.MAXIMIZED_BOTH);

    setLayout(null);
    Dimension screen =
        Toolkit.getDefaultToolkit().getScreenSize();

int width = screen.width;
int height = screen.height;

int leftWidth = (int)(width * 0.40);

int rightWidth = (int)(width * 0.60);

    setLocationRelativeTo(null);

    setDefaultCloseOperation(EXIT_ON_CLOSE);

    getContentPane().setBackground(
            new Color(173, 216, 230)
    );
    // RIGHT SIDE IMAGE

// RIGHT SIDE FULL IMAGE

ImageIcon bgIcon =
        new ImageIcon("login.jpeg");

Image bgImg =
        bgIcon.getImage().getScaledInstance(
                rightWidth,
                height,
                Image.SCALE_SMOOTH
        );

JLabel imageLabel =
        new JLabel(
                new ImageIcon(bgImg)
        );

imageLabel.setBounds(
        leftWidth,
        0,
        rightWidth,
        height
);

add(imageLabel);

        JLabel heading =
        new JLabel(
                "BREWBERRY CAFE",
                SwingConstants.CENTER
        );

heading.setFont(
        new Font(
                "Arial",
                Font.BOLD,
                52
        )
);

heading.setBounds(
        40,
        120,
        leftWidth - 80,
        80
);
        add(heading);

        // USERNAME
        JLabel userLabel =
                new JLabel("Username:");

        userLabel.setFont(new Font("Arial", Font.BOLD, 32));

userLabel.setBounds(
        60,
        280,
        180,
        50
);

        add(userLabel);

        usernameField =
                new JTextField();

        usernameField.setFont(new Font("Arial", Font.PLAIN, 28));
usernameField.setHorizontalAlignment(JTextField.CENTER);
usernameField.setBounds(
        60,
        340,
        leftWidth - 120,
        60
);

        add(usernameField);

        // PASSWORD
        JLabel passLabel =
                new JLabel("Password:");

       passLabel.setFont(new Font("Arial", Font.BOLD, 32));

passLabel.setBounds(
        60,
        450,
        180,
        50
);

        add(passLabel);

        passwordField =
                new JPasswordField();

       passwordField.setFont(new Font("Arial", Font.PLAIN, 28));
passwordField.setHorizontalAlignment(JTextField.CENTER);
passwordField.setBounds(
        60,
        510,
        leftWidth - 120,
        60
);
        add(passwordField);

        // LOGIN BUTTON
        loginButton =
                new JButton("Login");

      loginButton.setFont(new Font("Arial", Font.BOLD, 24));

loginButton.setBounds(
        60,
        650,
        180,
        60
);

        loginButton.setBackground(
                new Color(70, 130, 180)
        );

        loginButton.setForeground(Color.WHITE);

        loginButton.setFocusPainted(false);

        loginButton.addActionListener(this);

        add(loginButton);

        // CLEAR BUTTON
        clearButton =
                new JButton("Clear");

       clearButton.setFont(new Font("Arial", Font.BOLD, 24));

clearButton.setBounds(
        280,
        650,
        180,
        60
);
        clearButton.setBackground(
                new Color(112, 128, 144)
        );

        clearButton.setForeground(Color.WHITE);

        clearButton.setFocusPainted(false);

        clearButton.addActionListener(this);

        add(clearButton);

        setVisible(true);
    }

    public void actionPerformed(
            ActionEvent e
    ) {

        if (e.getSource()
                == loginButton) {

            String username =
                    usernameField.getText();

            String password =
                    String.valueOf(
                            passwordField.getPassword()
                    );

            if (username.equals("Brewberry")
                    && password.equals("2207")) {

                JOptionPane.showMessageDialog(
                        this,
                        "Login Successful"
                );

                dispose();

                new MainPage();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Username or Password"
                );
            }
        }

        else if (e.getSource()
                == clearButton) {

            usernameField.setText("");

            passwordField.setText("");
        }
    }
}

// ================= MAIN PAGE =================

class MainPage extends JFrame
        implements ActionListener {
                

    JTextArea billArea;
    String receiptContent = "";
    JButton printButton;
    JLabel totalLabel;
    
    JButton calculateButton;
    JButton clearButton;
    JButton exitButton;

   // FOOD NAMES
String[] foodNames = {

        "Coffee",
        "Tea",
        "Sandwich",
        "Pizza",

        "Burger",
        "French Fries",
        "Pasta",
        "Ice Cream",

        "Cold Coffee",
        "Momos",
        "Noodles",
        "Cake",

        "Dosa",
        "Paneer Tikka",
        "Milkshake",
        "Cupcake",

        "Veg Roll",
        "Spring Roll",
        "Manchurian",
        "Fried Rice",

        "Hot Chocolate",
        "Brownie",
        "Pav Bhaji",
        "Chowmein",

        "Idli",
        "Samosa",
        "Cheese Pizza",
        "White Sauce Pasta",

        "Veg Burger",
        "Chocolate Shake",
        "Garlic Bread",
        "Donut",

        "Tandoori Pizza",
        "Paneer Burger",
        "Masala Fries",
        "Oreo Shake",

        "Falooda",
        "Veg Biryani",
        "Cheese Sandwich",
        "Mojito",

        "Red Sauce Pasta",
        "Masala Dosa",
        "Cheese Fries",
        "Paneer Pizza",

        "Chocolate Cake",
        "Strawberry Shake",
        "Veg Momos",
        "Lemon Soda"
};

// IMAGE FILES
String[] foodImages = {

        "coffee.jpg",
        "tea.jpg",
        "sandwich.jpg",
        "pizza.jpg",

        "burger.jpg",
        "fries.jpg",
        "pasta.jpg",
        "icecream.jpg",

        "coldcoffee.jpg",
        "momos.jpg",
        "noodles.jpg",
        "cake.jpg",

        "dosa.jpg",
        "paneer.jpg",
        "milkshake.jpg",
        "cupcake.jpg",

        "vegroll.jpg",
        "springroll.jpg",
        "manchurian.jpg",
        "friedrice.jpg",

        "hotchocolate.jpg",
        "brownie.jpg",
        "pavbhaji.jpg",
        "chowmein.jpg",

        "idli.jpg",
        "samosa.jpg",
        "cheesepizza.jpg",
        "whitepasta.jpg",

        "vegburger.jpg",
        "chocoshake.jpg",
        "garlicbread.jpg",
        "donut.jpg",

        "tandooripizza.jpg",
        "paneerburger.jpg",
        "masalafries.jpg",
        "oreoshake.jpg",

        "falooda.jpg",
        "vegbiryani.jpg",
        "cheesesandwich.jpg",
        "mojito.jpg",

        "redpasta.jpg",
        "masaladosa.jpg",
        "cheesefries.jpg",
        "paneerpizza.jpg",

        "chocolatecake.jpg",
        "strawberryshake.jpg",
        "vegmomos.jpg",
        "lemonsoda.jpg"
};

// FOOD PRICES
int[] foodPrices = {

        50, 30, 100, 150,
        120, 80, 140, 90,

        110, 130, 120, 160,
        90, 180, 140, 70,

        100, 110, 150, 140,
        120, 90, 130, 125,

        60, 40, 200, 170,
        130, 150, 100, 80,

        220, 160, 95, 170,
        150, 190, 120, 110,

        160, 120, 130, 240,
        180, 160, 140, 70
};
    JLabel[] qtyLabels =
        new JLabel[48];
        
    private Connection connectDB() {

    try {

        Class.forName(
        "net.ucanaccess.jdbc.UcanaccessDriver");

        String url =
        "jdbc:ucanaccess://database/CafeDB.accdb";

        return DriverManager.getConnection(url);

    }

    catch (Exception e) {

        JOptionPane.showMessageDialog(this,
        "Database Connection Failed: "
        + e.getMessage());

        return null;
    }
}
private void saveToDatabase(String billText, double total) {

    try {

        Connection con = connectDB();

        if (con != null) {

            String query = "INSERT INTO bill_history (bill_text, total_amount, bill_date) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, billText);
            ps.setDouble(2, total);

            String date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
                    .format(new Date());

            ps.setString(3, date);

            ps.executeUpdate();

            con.close();
        }

    } catch (Exception e) {

        JOptionPane.showMessageDialog(this,
                "DB Save Error: " + e.getMessage());
    }
}
private double extractTotal(String bill) {

    try {

        String[] lines = bill.split("\n");

        for (String line : lines) {

            if (line.toLowerCase().contains("grand total")) {

                String value = line.replaceAll("[^0-9.]", "");

                return Double.parseDouble(value);
            }
        }

    } catch (Exception e) {
        return 0;
    }

    return 0;
}
private void createMenuBar() {

    JMenuBar menuBar = new JMenuBar();

    JMenu historyMenu = new JMenu("History");

    JMenuItem viewBills = new JMenuItem("View Bills");

    viewBills.addActionListener(new ActionListener() {

        public void actionPerformed(ActionEvent e) {

            showBillHistory();
        }
    });

    historyMenu.add(viewBills);

    menuBar.add(Box.createHorizontalGlue());

    menuBar.add(historyMenu);

    setJMenuBar(menuBar);
}

private void showBillHistory() {

    JFrame historyFrame =
            new JFrame("Bill History");

    historyFrame.setSize(1000, 500);

    historyFrame.setLocationRelativeTo(null);

    String[] columns = {
            "ID",
            "Bill Text",
            "Total Amount",
            "Bill Date"
    };

    DefaultTableModel model =
            new DefaultTableModel(columns, 0);

    JTable table =
            new JTable(model);

    table.setRowHeight(30);

    JScrollPane scrollPane =
            new JScrollPane(table);

    try {

        Connection con = connectDB();

        String query =
                "SELECT * FROM bill_history";

        PreparedStatement ps =
                con.prepareStatement(query);

        ResultSet rs =
                ps.executeQuery();

        while (rs.next()) {

            Vector<Object> row =
                    new Vector<Object>();

            row.add(rs.getInt("id"));

            row.add(rs.getString("bill_text"));

            row.add(rs.getDouble("total_amount"));

            row.add(rs.getString("bill_date"));

            model.addRow(row);
        }

        con.close();

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                this,
                "History Error: "
                        + e.getMessage()
        );
    }

    historyFrame.add(scrollPane);

    historyFrame.setVisible(true);
}
    public MainPage() {

        setTitle("Brewberry Cafe");

        setSize(1600, 900);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());
        createMenuBar();        
        getContentPane().setBackground(
                new Color(173, 216, 230)
        );

        // TITLE
        JLabel title =
                new JLabel(
                        "BREW BERRY CAFE ",
                        SwingConstants.CENTER
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        34
                )
        );

        title.setForeground(Color.BLUE);

        add(title, BorderLayout.NORTH);

        // SPLIT PANE
        JSplitPane splitPane =
                new JSplitPane(
                        JSplitPane.HORIZONTAL_SPLIT);

        splitPane.setDividerLocation(900);
        splitPane.setResizeWeight(0.85);

        // ================= FOOD PANEL =================

        JPanel foodPanel =
                new JPanel();

        foodPanel.setLayout(
        new GridLayout(
                12,
                4,
                20,
                20
        )
);


        foodPanel.setBackground(
                new Color(173, 216, 230)
        );

        for (int i = 0; i < 48; i++) {

            foodPanel.add(
                    createFoodCard(
                            i,
                            foodNames[i],
                            foodImages[i],
                            foodPrices[i]
                    )
            );
        }

        JScrollPane foodScroll =
                new JScrollPane(foodPanel);

        // ================= BILL PANEL =================

        JPanel billPanel =
                new JPanel();

        billPanel.setLayout(
                new BorderLayout(15, 15)
        );

        billPanel.setBackground(
                new Color(255, 248, 240)
        );

        billPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );

        // BILL HEADING
        JLabel billHeading =
                new JLabel(
                        "GENERATE BILL",
                        SwingConstants.CENTER
                );

        billHeading.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        30
                )
        );

        billHeading.setForeground(
                new Color(139, 69, 19)
        );

        billHeading.setOpaque(true);

        billHeading.setBackground(
                new Color(255, 228, 196)
        );

        billHeading.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(210, 180, 140),
                                2
                        ),
                        BorderFactory.createEmptyBorder(
                                15,
                                10,
                                15,
                                10
                        )
                )
        );

        billPanel.add(
                billHeading,
                BorderLayout.NORTH
        );

        // BILL AREA
        billArea =
                new JTextArea();

        billArea.setEditable(false);

        billArea.setFont(
                new Font(
                        "Monospaced",
                        Font.BOLD,
                        17
                )
        );

        billArea.setBackground(Color.WHITE);

        billArea.setForeground(
                new Color(60, 60, 60)
        );

        billArea.setMargin(
                new Insets(
                        15,
                        15,
                        15,
                        15
                )
        );

        JScrollPane billScroll =
                new JScrollPane(billArea);

        billScroll.setBorder(
                BorderFactory.createLineBorder(
                        new Color(200, 200, 200),
                        2
                )
        );

        billPanel.add(
                billScroll,
                BorderLayout.CENTER
        );

        // TOTAL LABEL
        totalLabel =
                new JLabel(
                        "Total: 0 Rs",
                        SwingConstants.CENTER
                );

        totalLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        26
                )
        );

        totalLabel.setForeground(
                new Color(0, 102, 51)
        );

        totalLabel.setOpaque(true);

        totalLabel.setBackground(
                new Color(230, 255, 230)
        );

        totalLabel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(0, 153, 76),
                                2
                        ),
                        BorderFactory.createEmptyBorder(
                                15,
                                10,
                                15,
                                10
                        )
                )
        );

        // ================= BUTTON PANEL =================

       JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        buttonPanel.setBackground(
                new Color(255, 248, 240)
        );

        calculateButton =
                new JButton("Calculate");

        clearButton =
                new JButton("Clear");

        exitButton =
                new JButton("Exit");
        printButton = new JButton("Save");
        Dimension btnSize =
                new Dimension(130, 45);

        calculateButton.setPreferredSize(btnSize);
        clearButton.setPreferredSize(btnSize);
        exitButton.setPreferredSize(btnSize);
        printButton.setPreferredSize(btnSize);
        Font btnFont =
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                );

        calculateButton.setFont(btnFont);
        clearButton.setFont(btnFont);
        exitButton.setFont(btnFont);
        printButton.setFont(btnFont);
        // MODERN BUTTON COLORS

        calculateButton.setBackground(
                new Color(70, 130, 180)
        );

        calculateButton.setForeground(
                Color.WHITE
        );

        clearButton.setBackground(
                new Color(112, 128, 144)
        );

        clearButton.setForeground(
                Color.WHITE
        );

        exitButton.setBackground(
                new Color(188, 143, 143)
        );

        exitButton.setForeground(
                Color.WHITE
        );
        printButton.setBackground(new Color(46, 139, 87));

        printButton.setForeground(Color.WHITE);


        calculateButton.setFocusPainted(false);
        clearButton.setFocusPainted(false);
        exitButton.setFocusPainted(false);
        printButton.setFocusPainted(false);
        calculateButton.addActionListener(this);
        clearButton.addActionListener(this);
        exitButton.addActionListener(this);
        printButton.addActionListener(this);
        buttonPanel.add(calculateButton);

        buttonPanel.add(
                Box.createHorizontalStrut(15)
        );

        buttonPanel.add(clearButton);

        buttonPanel.add(
                Box.createHorizontalStrut(15)
        );
        buttonPanel.add(printButton);

        buttonPanel.add(Box.createHorizontalStrut(15));
        buttonPanel.add(exitButton);

        JPanel bottomBillPanel =
                new JPanel(
                        new BorderLayout(10, 10)
                );

        bottomBillPanel.setBackground(
                new Color(255, 248, 240)
        );

        bottomBillPanel.add(
                totalLabel,
                BorderLayout.NORTH
        );

        bottomBillPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        billPanel.add(
                bottomBillPanel,
                BorderLayout.SOUTH
        );

        // ADD TO SPLIT PANE
        splitPane.setLeftComponent(foodScroll);

        splitPane.setRightComponent(billPanel);

        add(splitPane, BorderLayout.CENTER);

        setVisible(true);
    }

    // ================= FOOD CARD =================

    private JPanel createFoodCard(
            int index,
            String name,
            String imagePath,
            int price
    ) {

        JPanel panel =
                new JPanel();

        panel.setLayout(
                new BoxLayout(
                        panel,
                        BoxLayout.Y_AXIS
                )
        );

        panel.setBackground(Color.WHITE);

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                Color.GRAY,
                                2
                        ),
                        BorderFactory.createEmptyBorder(
                                10,
                                10,
                                10,
                                10
                        )
                )
        );

        // IMAGE
        ImageIcon icon =
                new ImageIcon(imagePath);

        Image img =
                icon.getImage().getScaledInstance(
                        160,
                        120,
                        Image.SCALE_SMOOTH
                );

        JLabel imageLabel =
                new JLabel(
                        new ImageIcon(img)
                );

        imageLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        // NAME
        JLabel nameLabel =
                new JLabel(name);

        nameLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        nameLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        // PRICE
        JLabel priceLabel =
                new JLabel(
                        "Price: " + price + " Rs"
                );

        priceLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        16
                )
        );

        priceLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        // QUANTITY PANEL
        JPanel qtyPanel =
                new JPanel();

        qtyPanel.setBackground(Color.WHITE);

        JButton minus =
                new JButton("-");

        JButton plus =
                new JButton("+");

        final JLabel qtyLabel =
                new JLabel("0");

        qtyLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        20
                )
        );

        qtyLabels[index] =
                qtyLabel;

        plus.addActionListener(
                new ActionListener() {

                    public void actionPerformed(
                            ActionEvent e
                    ) {

                        int qty =
                                Integer.parseInt(
                                        qtyLabel.getText()
                                );

                        qty++;

                        qtyLabel.setText(
                                String.valueOf(qty)
                        );
                    }
                }
        );

        minus.addActionListener(
                new ActionListener() {

                    public void actionPerformed(
                            ActionEvent e
                    ) {

                        int qty =
                                Integer.parseInt(
                                        qtyLabel.getText()
                                );

                        if (qty > 0) {
                            qty--;
                        }

                        qtyLabel.setText(
                                String.valueOf(qty)
                        );
                    }
                }
        );

        qtyPanel.add(minus);
        qtyPanel.add(qtyLabel);
        qtyPanel.add(plus);

        panel.add(imageLabel);

        panel.add(
                Box.createVerticalStrut(10)
        );

        panel.add(nameLabel);

        panel.add(
                Box.createVerticalStrut(5)
        );

        panel.add(priceLabel);

        panel.add(
                Box.createVerticalStrut(10)
        );

        panel.add(qtyPanel);

        return panel;
    }

    // ================= BUTTON ACTION =================

    public void actionPerformed(
            ActionEvent e
    ) {

        // CALCULATE
        if (e.getSource()
                == calculateButton) {

            double total = 0;

            StringBuilder bill =
                    new StringBuilder();

            bill.append(
                    "====================================\n"
            );

            bill.append(
                    "           BREWBERRY CAFE          \n"
            );

            bill.append(
                    "====================================\n\n"
            );

            bill.append(
                    String.format(
                            "%-18s %-8s %-10s\n",
                            "Item",
                            "Qty",
                            "Amount"
                    )
            );

            bill.append(
                    "------------------------------------\n"
            );

           for (int i = 0; i < 48; i++) {

                int qty =
                        Integer.parseInt(
                                qtyLabels[i].getText()
                        );

                if (qty > 0) {

                    double amount =
                            qty * foodPrices[i];

                    total += amount;

                    bill.append(
                            String.format(
                                    "%-18s %-8d %-10.2f\n",
                                    foodNames[i],
                                    qty,
                                    amount
                            )
                    );
                }
            }

            bill.append(
                    "------------------------------------\n"
            );

            double gst =
                    total * 0.05;

            double finalTotal =
                    total + gst;

            bill.append(
                    String.format(
                            "%-20s %.2f Rs\n",
                            "Subtotal:",
                            total
                    )
            );

            bill.append(
                    String.format(
                            "%-20s %.2f Rs\n",
                            "GST (5%):",
                            gst
                    )
            );

            bill.append(
                    "------------------------------------\n"
            );

            bill.append(
                    String.format(
                            "%-20s %.2f Rs\n",
                            "Grand Total:",
                            finalTotal
                    )
            );

            bill.append(
                    "====================================\n"
            );

            bill.append(
                    "\n     Thank You! Visit Again \n"
            );

            bill.append(
                    "===================================="
            );

            billArea.setText(
                    bill.toString()
            );
            receiptContent = bill.toString();

            totalLabel.setText(
                    "Grand Total: "
                            + String.format("%.2f", finalTotal)
                            + " Rs"
            );
        }

        // CLEAR
        else if (e.getSource()
                == clearButton) {

           for (int i = 0; i < 48; i++) {

                qtyLabels[i].setText("0");
            }

            billArea.setText("");

            totalLabel.setText(
                    "Total: 0 Rs"
            );
        }

        // EXIT
        else if (e.getSource()
                == exitButton) {

            System.exit(0);
        }
        else if (e.getSource() == printButton) {

    if (receiptContent.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Please Generate Bill First"
        );

    }

    else {

        String items = "";

for (int i = 0; i < 48; i++) {

    int qty =
            Integer.parseInt(
                    qtyLabels[i].getText()
            );

    if (qty > 0) {

        items += foodNames[i] + ", ";
    }
}

if (items.endsWith(", ")) {

    items = items.substring(0,
            items.length() - 2);
}

saveToDatabase(
        items,
        extractTotal(receiptContent)
);

        JOptionPane.showMessageDialog(
                this,
                "Bill Stored Successfully in Database"
        );
    }
}
    }
}
