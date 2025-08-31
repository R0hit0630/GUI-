public class Retailer extends Store {

    private int vatInclusivePrice;
    private int loyaltyPoint;
    private boolean isPaymentOnline;
    private String purchasedYear;

    public Retailer(int storeId, String storeName, String location, String openingHour,double totalSales, double totalDiscount, int vatInclusivePrice,
    boolean isPaymentOnline, String purchasedYear) {

        // Call superclass constructor with 4 parameters
        super(storeId, storeName, location, openingHour);

        setTotalSales(totalSales);
        setTotalDiscount(totalDiscount);
        this.vatInclusivePrice = vatInclusivePrice;
        this.isPaymentOnline = isPaymentOnline;
        this.purchasedYear = purchasedYear;
        this.loyaltyPoint = 0;
    }

    //Getter/ Accessor methods
    public int getVatInclusivePrice() {
        return this.vatInclusivePrice;
    }

    public int getLoyaltyPoint() {
        return this.loyaltyPoint;
    }

    public boolean isPaymentOnline() {
        return this.isPaymentOnline;
    }

    public String getPurchasedYear() {
        return this.purchasedYear;
    }

    //Setter/Mutator method
    public void setIsPaymentOnline(boolean isPaymentOnline) {
        this.isPaymentOnline = isPaymentOnline;
    }

    public void setLoyaltyPoint(boolean isPaymentOnline, int vatInclusivePrice) {
        if (isPaymentOnline) {
            this.loyaltyPoint = (int) (vatInclusivePrice * 0.01);
        }
    }

    public void removeProduct() {
        if (loyaltyPoint == 0
                && (purchasedYear.equals("2020") || purchasedYear.equals("2021") || purchasedYear.equals("2022"))) {
            vatInclusivePrice = 0;
            loyaltyPoint = 0;
            isPaymentOnline = false;
        }
    }
    public void display() {
        if (isPaymentOnline=true) {
            System.out.println("Product has been removed.");
            super.displayStoreDetails();
        } else {
            super.displayStoreDetails();
            System.out.println("VAT Inclusive Price: " + vatInclusivePrice);
            System.out.println("Loyalty Point: " + loyaltyPoint);
            System.out.println("Purchased Year: " + purchasedYear);
        }
    }
    
    
}