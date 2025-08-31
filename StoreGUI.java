import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JPanel;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.JCheckBox;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;

public class StoreGUI implements ActionListener{
    private JFrame frame;
    private JLabel storeLabel,main,departmentswitch,openingHourR,retailersale,retailerswitch, retailerMP, title, storeid,storeidR, storename,storenameR, Location, LocationR,openinghour,markedprice, product, totaldiscount,totaldiscountR, totalsale, totalsaleR,purchasedYear,vatprice;
    private JButton calculate, add,remove,loyalty, cleardepartment,clearretailer, display,displayD,department,retailer,home1,home2,addretailer;
    private JTextField textidR, idtext, nametext,textnameR, Locationtext,retailertext,textMP,  textLocationR, timetext, texttimeR, producttext, totaldiscounttext,texttotaldiscountR ,textsaleR, saletext,markedtext,vattext;
    private JPanel mainpanel,Departmentpanel,retailerpanel;
    private JComboBox year;
    private JTextArea TextArea;
    private JCheckBox IsInSale, IsPaymentOnlinecheckbox;

    private ArrayList<Store>storearray = new ArrayList<Store>();
    public StoreGUI() {
        frame = new JFrame("23056325 Rohit Gubhaju");
        frame.setSize(850, 770);
        frame.setLayout(null);

        storeLabel = new JLabel("STORE");
        storeLabel.setFont(new Font("Arial", Font.BOLD, 80));
        storeLabel.setBounds(300, 10, 450, 70);
        frame.add(storeLabel);

        //****************************mainpanel************************************//

        mainpanel = new JPanel();
        mainpanel.setBounds(0, 0, 850, 770);
        mainpanel.setLayout(null);
        mainpanel.setBackground(new Color(235, 224, 213));

        
        department = new JButton("Go To Department");
        department.setBounds(90,400,200,30);
        department.setBackground(new Color(227, 192, 153));
        retailer =new JButton ("Go To Retailer");
        retailer.setBounds(570,400,200,30);
        retailer.setBackground(new Color(227, 192, 153));

        departmentswitch = new JLabel("Department");
        departmentswitch.setFont(new Font("Arial", Font.BOLD, 40));
        departmentswitch.setBackground(new Color(227, 92, 153));
        departmentswitch.setBounds(90,340,260,55);
        retailerswitch = new JLabel("Retailer");
        retailerswitch.setBounds(600,340,200,55);
        retailerswitch.setFont(new Font("Arial", Font.BOLD, 40));
        main = new JLabel("welcome to Home Store");
        main.setFont(new Font("Arial", Font.BOLD, 30));
        main.setBounds(240,140,390,55);

        mainpanel.add(department);
        mainpanel.add(retailer);
        mainpanel.add(departmentswitch);
        mainpanel.add(retailerswitch);
        mainpanel.add(main);

        //************************ Department Panel********************************//

        Departmentpanel = new JPanel();
        Departmentpanel.setBounds(0, 0, 850, 770);
        Departmentpanel.setBackground(new Color(227, 192, 153));
        Departmentpanel.setLayout(null);

        //********** inserting component to Department panel*************************
        title = new JLabel("DEPARTMENT");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setBounds(350, 90, 240, 40);

        storeid = new JLabel("Store ID:");
        storeid.setBounds(10, 150, 200, 55);
        storeid.setFont(new Font("Arial", Font.BOLD, 20));

        idtext = new JTextField("");
        idtext.setBounds(95, 165, 220, 40);

        storename = new JLabel("Store Name:");
        storename.setBounds(490, 150, 200, 55);
        storename.setFont(new Font("Arial", Font.BOLD, 20));

        nametext = new JTextField("");
        nametext.setBounds(610, 165, 220, 40);

        Location = new JLabel("Location:");
        Location.setBounds(10, 230, 200, 55);
        Location.setFont(new Font("Arial", Font.BOLD, 20));

        Locationtext = new JTextField("");
        Locationtext.setBounds(98, 245, 220, 40);

        openinghour = new JLabel("Opening Hour:");
        openinghour.setBounds(490, 230, 200, 55);
        openinghour.setFont(new Font("Arial", Font.BOLD, 20));

        timetext = new JTextField("");
        timetext.setBounds(630, 245, 195, 40);

        product = new JLabel("Product Name:");
        product.setBounds(10, 344, 200, 55);
        product.setFont(new Font("Arial", Font.BOLD, 20));

        producttext = new JTextField("");
        producttext.setBounds(150, 360, 290, 40);

        totaldiscount = new JLabel("Total discount:");
        totaldiscount.setBounds(10, 410, 200, 55);
        totaldiscount.setFont(new Font("Arial", Font.BOLD, 20));

        totaldiscounttext = new JTextField("");
        totaldiscounttext.setBounds(154, 425, 290, 40);

        totalsale = new JLabel("Total Sales:");
        totalsale.setBounds(10, 480, 200, 55);
        totalsale.setFont(new Font("Arial", Font.BOLD, 20));

        saletext = new JTextField("");
        saletext.setBounds(124, 495, 320, 40);

        markedprice = new JLabel("marked price:");
        markedprice.setBounds(10, 550, 200, 55);
        markedprice.setFont(new Font("Arial", Font.BOLD, 20));

        markedtext = new JTextField("");
        markedtext.setBounds(130, 565, 200, 40);

        calculate = new JButton("Calculate totaldiscount");
        calculate.setBounds(590, 490, 240, 35);
        calculate.setBackground(new Color(161, 120, 92));

        IsInSale = new JCheckBox("Is In Sale");
        IsInSale.setFont(new Font("Arial", Font.BOLD, 16));
        IsInSale.setBounds(590, 620, 240, 35);
        IsInSale.setBackground(new Color(161, 120, 92));

        add = new JButton("Add Department");
        add.setBounds(590, 530, 240, 35);
        Departmentpanel.add(add);
        add.setBackground(new Color(161, 120, 92));

        displayD = new JButton("Display");
        displayD.setBounds(590, 570, 240, 35);
        displayD.setBackground(new Color(161, 120, 92));

        cleardepartment = new JButton("Clear");
        cleardepartment.setBounds(590, 680, 240, 35);
        cleardepartment.setBackground(new Color(161, 120, 92));

        home1 = new JButton("Go to Home");
        home1.setBounds(10, 680, 240, 35);
        home1.setBackground(new Color(161, 120, 92));

        // Adding the components to the department panel
        Departmentpanel.add(title);
        Departmentpanel.add(storeid);
        Departmentpanel.add(idtext);
        Departmentpanel.add(storename);
        Departmentpanel.add(nametext);
        Departmentpanel.add(Location);
        Departmentpanel.add(Locationtext);
        Departmentpanel.add(openinghour);
        Departmentpanel.add(timetext);
        Departmentpanel.add(product);
        Departmentpanel.add(producttext);
        Departmentpanel.add(totaldiscount);
        Departmentpanel.add(totaldiscounttext);
        Departmentpanel.add(totalsale);
        Departmentpanel.add(saletext);
        Departmentpanel.add(markedprice);
        Departmentpanel.add(markedtext);
        Departmentpanel.add(IsInSale);
        Departmentpanel.add(calculate);
        Departmentpanel.add(displayD);
        Departmentpanel.add(cleardepartment);
        Departmentpanel.add(home1);

        //************************* Retailer Panel***********************************
        retailerpanel =new JPanel();
        retailerpanel.setBounds(0,0,850,770);
        retailerpanel.setBackground(new Color(227, 192, 153));
        retailerpanel.setLayout(null);

        //*****************addind componet to retailer ******************************

        title = new JLabel("RETAILER");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setBounds(360, 90, 200, 40);

        storeidR = new JLabel("Store ID:");
        storeidR.setBounds(10, 150, 200, 55);
        storeidR.setFont(new Font("Arial", Font.BOLD, 20));

        textidR = new JTextField("");
        textidR.setBounds(95, 165, 220, 40);

        storenameR = new JLabel("Store Name:");
        storenameR.setBounds(490, 150, 200, 55);
        storenameR.setFont(new Font("Arial", Font.BOLD, 20));

        textnameR = new JTextField("");
        textnameR.setBounds(610, 165, 220, 40);

        LocationR = new JLabel("Location:");
        LocationR.setBounds(10, 230, 200, 55);
        LocationR.setFont(new Font("Arial", Font.BOLD, 20));

        textLocationR = new JTextField("");
        textLocationR.setBounds(105, 245, 220, 40);

        openingHourR = new JLabel("Opening Hour:");
        openingHourR.setBounds(490, 230, 200, 55);
        openingHourR.setFont(new Font("Arial", Font.BOLD, 20));

        texttimeR = new JTextField("");
        texttimeR.setBounds(630, 245, 195, 40);

        totaldiscountR = new JLabel("Total Discount:");
        totaldiscountR.setBounds(10, 344, 200, 55);
        totaldiscountR.setFont(new Font("Arial", Font.BOLD, 20));

        texttotaldiscountR = new JTextField("");
        texttotaldiscountR.setBounds(160, 360, 290, 40);

        retailersale = new JLabel("Total Sales:");
        retailersale.setBounds(10, 410, 200, 55);
        retailersale.setFont(new Font("Arial", Font.BOLD, 20));

        textsaleR = new JTextField("");
        textsaleR.setBounds(130, 425, 320, 40);

        retailerMP = new JLabel("Marked Price:");
        retailerMP.setBounds(10, 530, 200, 55);
        retailerMP.setFont(new Font("Arial", Font.BOLD, 20));

        textMP = new JTextField("");
        textMP.setBounds(220, 530, 280, 40);

        addretailer = new JButton("Add Retailer");
        addretailer.setBounds(690,530,140,35);
        addretailer.setBackground(new Color(161, 120, 92));

        remove = new JButton("Remove");
        remove.setBounds(690,490,140,35);
        remove.setBackground(new Color(161, 120, 92));

        vatprice = new JLabel("VatInclucive Price:");
        vatprice.setBounds(10, 480, 200, 55);
        vatprice.setFont(new Font("Arial", Font.BOLD, 20));

        vattext = new JTextField("");
        vattext.setBounds(190, 495, 260, 40);

        purchasedYear= new JLabel(" Purchased Year");
        purchasedYear.setFont(new Font("Arial", Font.BOLD, 20));
        purchasedYear.setBounds(530, 440, 200, 35);

        String []Year = {"  YEARS","2020","2021","2023"};
        JComboBox<String>year=new JComboBox<>(Year);
        year.setBounds(690,440,140,35);

        IsPaymentOnlinecheckbox = new JCheckBox("In Sale online");
        IsPaymentOnlinecheckbox .setFont(new Font("Arial", Font.BOLD, 17));
        IsPaymentOnlinecheckbox.setBounds(590, 645, 240, 35);
        IsPaymentOnlinecheckbox.setBackground(new Color(161, 120, 92));

        display = new JButton("Display");
        display.setBounds(590, 570, 240, 35);
        display.setBackground(new Color(161, 120, 92));

        loyalty = new JButton("Loyalty point");
        loyalty.setBounds(590, 610, 240, 35);
        loyalty.setBackground(new Color(161, 120, 92));

        clearretailer = new JButton("Clear");
        clearretailer.setBounds(590, 680, 240, 35);
        clearretailer.setBackground(new Color(161, 120, 92));

        home2 = new JButton("Go to Home");
        home2.setBounds(10, 680, 240, 35);
        home2.setBackground(new Color(161, 120, 92));

        //********************** adding componet to the panel************************
        retailerpanel.add(title);
        retailerpanel.add(retailerMP);
        retailerpanel.add(textMP);
        retailerpanel.add(storeidR);
        retailerpanel.add(IsPaymentOnlinecheckbox);
        retailerpanel.add(textidR);
        retailerpanel.add(storenameR);
        retailerpanel.add(textnameR);
        retailerpanel.add(LocationR);
        retailerpanel.add(textLocationR);
        retailerpanel.add(remove);
        retailerpanel.add(openingHourR);
        retailerpanel.add(texttimeR);
        retailerpanel.add(vatprice);
        retailerpanel.add(vattext);
        retailerpanel.add(totaldiscountR);
        retailerpanel.add(texttotaldiscountR);
        retailerpanel.add(retailersale);
        retailerpanel.add(textsaleR);
        retailerpanel.add(addretailer);
        retailerpanel.add(purchasedYear);
        retailerpanel.add(year);
        retailerpanel.add(display);
        retailerpanel.add(clearretailer);
        retailerpanel.add(home2);
        retailerpanel.add(loyalty);

        frame.setVisible(true);
        mainpanel.setVisible(true);
        Departmentpanel.setVisible(false);
        retailerpanel.setVisible(false);


        frame.add(Departmentpanel);
        frame.add(mainpanel);
        frame.add(retailerpanel);

        department.addActionListener(this);
        add.addActionListener(this);
        retailer.addActionListener(this);
        home1.addActionListener(this);
        home2.addActionListener(this);
        cleardepartment.addActionListener(this);
        clearretailer.addActionListener(this);
        addretailer.addActionListener(this);
        calculate.addActionListener(this);
        display.addActionListener(this);
        displayD.addActionListener(this);
        loyalty.addActionListener(this);
        remove.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent a){
        if (a.getSource() == department){
            int respone = JOptionPane.showConfirmDialog(frame, "Do you go to department", "Error", JOptionPane.YES_NO_OPTION);
            if(respone == JOptionPane.YES_OPTION){
                if (mainpanel != null) mainpanel.setVisible(false);
                if (retailerpanel != null) retailerpanel.setVisible(false);
                if (Departmentpanel != null) Departmentpanel.setVisible(true);
            }

        } else if (a.getSource() == retailer) {
            int respone = JOptionPane.showConfirmDialog(frame, "Do you go to retailer", "Error", JOptionPane.YES_NO_OPTION);
            if(respone == JOptionPane.YES_OPTION){
                if (mainpanel != null) mainpanel.setVisible(false);
                if (retailerpanel != null) retailerpanel.setVisible(true);
                if (Departmentpanel != null) Departmentpanel.setVisible(false);
            }

        } else if (a.getSource() == home1 || a.getSource() == home2){
            int respone = JOptionPane.showConfirmDialog(frame, "Do you go to Home", "Error", JOptionPane.YES_NO_OPTION);
            if(respone == JOptionPane.YES_OPTION){
                if (mainpanel != null) mainpanel.setVisible(true);
                if (retailerpanel != null) retailerpanel.setVisible(false);
                if (Departmentpanel != null) Departmentpanel.setVisible(false);
            }

        }
        if (a.getSource() == add) {
            // Check if any field is empty before adding the department
            if (idtext.getText().isEmpty() || nametext.getText().isEmpty() || Locationtext.getText().isEmpty() || timetext.getText().isEmpty() || producttext.getText().isEmpty() || saletext.getText().isEmpty() || totaldiscounttext.getText().isEmpty() || markedtext.getText().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill in all fields.");
                return;
            } else {
                try {
                    int storeid = Integer.parseInt(idtext.getText());
                    String storename = nametext.getText();
                    String location = Locationtext.getText();
                    String openinghour = timetext.getText();
                    String product = producttext.getText();
                    double totalsale = Double.parseDouble(saletext.getText());
                    double totaldiscount = Double.parseDouble(totaldiscounttext.getText());
                    double markedprice = Double.parseDouble(markedtext.getText());

                    // Check if the department list is empty

                    if (storearray.isEmpty()) {
                        Department department = new Department(storeid, storename, location, openinghour, totalsale, totaldiscount, product, markedprice);
                        storearray.add(department);
                        JOptionPane.showMessageDialog(frame, "Department added successfully.");
                    } else {
                        // Check for duplicate storeId
                        boolean duplicate = false;
                        for (Store rohit : storearray) {
                            if (rohit.getStoreId() == storeid && rohit instanceof Department) {
                                duplicate = true;
                                break;
                            }
                        }

                        if (duplicate) {
                            JOptionPane.showMessageDialog(frame, "Department with storeID already exists.");
                        } else {
                            Department dep = new Department(storeid, storename, location, openinghour, totalsale, totaldiscount, product, markedprice);
                            storearray.add(dep);
                            JOptionPane.showMessageDialog(frame, "Department added successfully.");
                        }
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(frame, "Invalid input. Please enter valid numbers for storeID, totalsale, totaldiscount, and markedprice.");
                }
            }
        }
        if (a.getSource() == addretailer) {
            // Check if any field is empty before adding the retailer
            if (textidR.getText().isEmpty() ||
            textnameR.getText().isEmpty() ||
            textLocationR.getText().isEmpty() || 
            texttimeR.getText().isEmpty() ||
            textsaleR.getText().isEmpty() ||
            texttotaldiscountR.getText().isEmpty() || 
            textMP.getText().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill in all fields.");
                return;
            } else {
                try {
                    int storeidR = Integer.parseInt(textidR.getText());
                    int vatprice = Integer.parseInt(vattext.getText());
                    String storenameR = textnameR.getText();
                    String LocationR = textLocationR.getText();
                    String openingHourR = texttimeR.getText();
                    double retailersale = Double.parseDouble(textsaleR.getText());
                    double totaldiscountR = Double.parseDouble(texttotaldiscountR.getText());
                    boolean IsPaymentOnline = IsPaymentOnlinecheckbox.isSelected();
                    String PurchasedYear = (String)year.getSelectedItem();

                    // Check if the retailer list is empty
                    if (storearray.isEmpty()) {
                        Retailer retailer = new Retailer(storeidR,storenameR, LocationR, openingHourR,retailersale, totaldiscountR,vatprice,IsPaymentOnline, PurchasedYear);
                        storearray.add(retailer);
                        JOptionPane.showMessageDialog(frame, "Retailer added successfully.");
                    } else {
                        // Check for duplicate storeId
                        boolean duplicate = false;
                        for (Store rohit : storearray) {
                            if (rohit.getStoreId() == storeidR && rohit instanceof Retailer) {
                                duplicate = true;
                                break;
                            }
                        }

                        if (duplicate) {
                            JOptionPane.showMessageDialog(frame, "Retailer with storeID already exists.");
                        } else {
                            Retailer ret = new Retailer(storeidR,storenameR, LocationR, openingHourR,retailersale, totaldiscountR,  vatprice,IsPaymentOnline, PurchasedYear);
                            storearray.add(ret);
                            JOptionPane.showMessageDialog(frame, "Retailer added successfully.");
                        }
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(frame, "Invalid input. Please enter valid numbers for storeID, totalsale, totaldiscount, and markedprice.");
                }
            }
        }
        if (a.getSource() == cleardepartment){
            idtext.setText("");
            nametext.setText("");
            Locationtext.setText("");
            timetext.setText("");
            producttext.setText("");
            saletext.setText("");
            totaldiscounttext.setText("");
            markedtext.setText("");
        }
        if (a.getSource() == clearretailer){
            textidR.setText("");
            textnameR.setText("");
            textLocationR.setText("");
            texttimeR.setText("");
            textsaleR.setText("");
            texttotaldiscountR.setText("");
            vattext.setText("");
            textMP.setText("");
            year.setSelectedIndex(0);  // Reset to the first item in the combo box
            IsPaymentOnlinecheckbox.setSelected(false); // Uncheck the checkbox
        }
        if (a.getSource() == calculate){
            try {
                // Retrieve and parse the store ID from the text field
                int storeid = Integer.parseInt(idtext.getText());
                // Check the state of the isInSales checkbox
                boolean IsInSales = IsInSale.isSelected();
                double markedPrice = Double.parseDouble(markedtext.getText());

                // Iterate over the list of stores to find the matching store ID
                for (Store store : storearray) {
                    if (store.getStoreId() == storeid && store instanceof Department) {
                        Department department = (Department) store;

                        // Calculate discount price based on sale status and marked price
                        department.calculateDiscountPrice(IsInSales, markedPrice);

                        // Display the calculated selling price
                        JOptionPane.showMessageDialog(frame, 
                            "Discount calculated. Selling Price: " + String.format("%.2f", department.getSellingPrice()));
                        return;
                    }
                }

                // Show an error message if no matching store is found
                JOptionPane.showMessageDialog(frame, 
                    "Store ID not found or store is not a department.", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);

            } catch (NumberFormatException ex) {
                // Show an error message if the store ID is not a valid integer
                JOptionPane.showMessageDialog(frame, 
                    "Please enter a valid Store ID and Marked Price.", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
        if (a.getSource() == display){
            if (storearray.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No retailers to display.", "Information", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            // Build the display text
            String displayText = "Retailers:\n";
            for (Store store : storearray) {
                if (store instanceof Retailer) {
                    Retailer retailer = (Retailer) store;
                    displayText += "Store ID: " + retailer.getStoreId() + "\n" +
                    "Store Name: " + retailer.getStoreName() + "\n" +
                    "Location: " + retailer.getLocation() + "\n" +
                    "Opening Hour: " + retailer.getOpeningHour() + "\n" +
                    "Total Sales: " + retailer.getTotalSales() + "\n" +
                    "Total Discount: " + retailer.getTotalDiscount() + "\n" +
                    "VAT Inclusive Price: " + retailer.getVatInclusivePrice() + "\n" +
                    "Is Payment Online: " + retailer.isPaymentOnline() + "\n" +
                    "Loyalty Points: " + retailer.getLoyaltyPoint() + "\n" +
                    "Purchased Year: " + retailer.getPurchasedYear() + "\n\n";
                }
            }

            // Display the retailer details in a text area with scroll pane
            TextArea = new JTextArea(displayText);
            TextArea.setEditable(false);
            JOptionPane.showMessageDialog(frame, new JScrollPane(TextArea), "Retailer Details", JOptionPane.INFORMATION_MESSAGE);
        }
        if (a.getSource() == displayD){
            if (storearray.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No departments to display.", "Information", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            // Build the display text using string concatenation
            String displayText = "Departments:\n";
            for (Store store : storearray) {
                if (store instanceof Department) {
                    Department department = (Department) store;
                    displayText += "Store ID: " + department.getStoreId() + "\n" +
                    "Store Name: " + department.getStoreName() + "\n" +
                    "Location: " + department.getLocation() + "\n" +
                    "Opening Hour: " + department.getOpeningHour() + "\n" +
                    "Product Name: " + department.getProductName() + "\n" +
                    "Total Discount: " + department.getTotalDiscount() + "\n" +
                    "Total Sales: " + department.getTotalSales() + "\n" +
                    "Marked Price: " + department.getMarkedPrice() + "\n";
                }
            }

            // Display the department details in a text area with scroll pane
            JTextArea textArea = new JTextArea(displayText);
            textArea.setEditable(false);
            JOptionPane.showMessageDialog(frame, new JScrollPane(textArea), "Department Details", JOptionPane.INFORMATION_MESSAGE);

        }
        if ( a.getSource() == loyalty){
            try {
                // Get store ID and payment online status from GUI
                int storeidR = Integer.parseInt(textidR.getText()); // Get Store ID
                boolean isPaymentOnline = IsPaymentOnlinecheckbox.isSelected(); // Get payment status

                boolean storeFound = false; // Flag to check if the store was found

                // Iterate through the storearray
                for (Store store : storearray) {
                    // Check if the store ID matches and if the store is a Retailer
                    if (store.getStoreId() == storeidR && store instanceof Retailer) {
                        Retailer retailer = (Retailer) store; // Cast Store to Retailer
                        int vatInclusivePrice = retailer.getVatInclusivePrice(); // Get VAT inclusive price
                        retailer.setLoyaltyPoint(isPaymentOnline, vatInclusivePrice); // Set loyalty points
                        // Display confirmation message with updated loyalty points
                        JOptionPane.showMessageDialog(frame, "Loyalty points set: " + retailer.getLoyaltyPoint());
                        storeFound = true; // Mark store as found
                        break; // Exit loop once store is found and updated
                    }
                }

                // If no store was found or it was not a Retailer
                if (!storeFound) {
                    JOptionPane.showMessageDialog(frame, "Store ID not found or store is not a retailer.", "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (NumberFormatException ex) {
                // Handle invalid Store ID format
                JOptionPane.showMessageDialog(frame, "Please enter a valid Store ID.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        if(a.getSource() == remove){
            try {
                // Retrieve the store ID from the text field
                int storeidR = Integer.parseInt(textidR.getText());

                boolean storeFound = false; // Flag to check if the store was found

                // Iterate through the store list
                for (Store store : storearray) {
                    // Check if the store ID matches and if the store is a Retailer
                    if (store.getStoreId() == storeidR && store instanceof Retailer) {
                        Retailer retailer = (Retailer) store; // Cast Store to Retailer
                        retailer.removeProduct(); // Call the removeProduct method
                        JOptionPane.showMessageDialog(frame, "Product removed successfully."); // Success message
                        storeFound = true; // Mark store as found
                        break; // Exit loop once store is found and product is removed
                    }
                }

                // If no store was found or it was not a Retailer
                if (!storeFound) {
                    JOptionPane.showMessageDialog(frame, "Store ID not found or store is not a retailer.", "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (NumberFormatException ex) {
                // Handle invalid Store ID format
                JOptionPane.showMessageDialog(frame, "Please enter a valid Store ID.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String []args){
        new StoreGUI();  
    }
}


