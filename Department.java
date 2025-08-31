public class Department extends Store {

    // Department attributes
    private String productName;
    private double markedPrice;
    private double sellingPrice;
    private boolean isInSales;

    public Department(int storeId, String storeName, String location, String openingHour, double totalSales, double totalDiscount, String productName, double markedPrice) {

        // Call superclass constructor with 4 parameters
        super(storeId, storeName, location, openingHour);

        setTotalSales(totalSales);
        setTotalDiscount(totalDiscount);

        this.productName = productName;
        this.markedPrice = markedPrice;

        // Initialize selling price to zero
        this.sellingPrice = 0.0;

        this.isInSales = true;
    }

    // Getter/Accessor methods
    public String getProductName() {
        return this.productName;
    }

    public double getMarkedPrice() {
        return this.markedPrice;
    }

    public double getSellingPrice() {
        return this.sellingPrice;
    }

    public boolean getIsInSales() {
        return this.isInSales;
    }

    // Setter method for marked price
    public void setMarkedPrice(double newMarkedPrice) {
        this.markedPrice = newMarkedPrice;
    }

    // Method to calculate discount price and selling price
    public void calculateDiscountPrice(boolean isInSales, double markedPrice) {
        if (isInSales) {
            double discount;
            if (markedPrice >= 5000) {
                discount = 0.2; // 20% discount
            } else if (markedPrice >= 3000 && markedPrice < 5000) {
                discount = 0.1; // 10% discount
            } else if (markedPrice >= 1000 && markedPrice < 3000) {
                discount = 0.05; // 5% discount
            } else {
                discount = 0.0; 
            }
            this.sellingPrice = markedPrice - (markedPrice * discount);
            super.setTotalDiscount(markedPrice * discount);
            this.isInSales = false;
        }
    }
    public void displayStoreDetails() {
        super.displayStoreDetails();
        if (isInSales) {
            System.out.println("Product Name: " + productName);
            System.out.println("Marked Price: " + markedPrice);
        } else {
            System.out.println("Product Name: " + productName);
            System.out.println("Selling Price: " + sellingPrice);
        }
    }

}
