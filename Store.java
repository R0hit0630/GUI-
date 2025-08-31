public class Store {//access modifier

  // Store attributes//
  private int storeId;
  private String storeName;
  private String location;
  private String openingHour;
  private double totalSales;
  private double totalDiscount;


  // Constructor to initialize store object//calling parameter
  public Store(int storeId, String storeName, String location, String openingHour) {
    this.storeId = storeId;
    this.storeName = storeName;
    this.location = location;
    this.openingHour = openingHour;
// Initialize sales and discount to zero
    this.totalSales = 0.0;             
    this.totalDiscount = 0.0;
  }

   // Getter/Accessor methods//calling local varriable
  public int getStoreId() {
    return this.storeId;
  }

  public String getStoreName() {
    return this.storeName;
  }

  public String getLocation() {
    return this.location;
  }

  public String getOpeningHour() {
    return this.openingHour;
  }

  public double getTotalSales() {
    return this.totalSales;
  }

  public double getTotalDiscount() {
    return this.totalDiscount;
  }

   // Setter/Mutator method for total sales
  public void setTotalSales(double newTotalSales) {
     // Add new sales to the existing total
    this.totalSales += newTotalSales;
  }

  // Setter/Mutator method for total discount
  public void setTotalDiscount(double newTotalDiscount) {
    // Add new discount to the existing total
    this.totalDiscount += newTotalDiscount;
  }

   // Method to display store information
  public void displayStoreDetails() {

    System.out.println("Store ID: " + storeId);
    System.out.println("Store Name: " + storeName);
    System.out.println("Location: " + location);
    System.out.println("Opening Hour: " + openingHour);

    if (totalSales == 0.0 && totalDiscount == 0.0) {
      System.out.println("No sales or discounts recorded yet.");
    } else {
      System.out.println("Total Sales: " + totalSales);
      System.out.println("Total Discount: " + totalDiscount);
    }
  }

}