public class Invoice {
    private Customer customer;
    private Vehicle vehicle;
    private int days;
    private int totalKm;
    private double base;
    private double discount;
    private double extraKmCost;
    private double taxRate;
    private double tax;
    private double deposit;
    private double serviceCharge;
    private double finalFee;

    public Invoice(Customer customer, Vehicle vehicle, int days, int totalKm,
                   double base, double discount, double extraKmCost,
                   double taxRate, double tax, double deposit, double serviceCharge, double finalFee) {
        this.customer = customer;
        this.vehicle = vehicle;
        this.days = days;
        this.totalKm = totalKm;
        this.base = base;
        this.discount = discount;
        this.extraKmCost = extraKmCost;
        this.taxRate = taxRate;
        this.tax = tax;
        this.deposit = deposit;
        this.serviceCharge = serviceCharge;
        this.finalFee = finalFee;
    }

    public void printInvoice() {
        System.out.println("\n=================== EcoRide Invoice ===================");
        System.out.println("Customer Name : " + customer.getName());
        customer.getCustomerInfo(); // Polymorphic info display

        System.out.println("\n--- Vehicle Details ---");
        System.out.println("Car ID: " + vehicle.getId());
        System.out.println("Model: " + vehicle.getModelName());
        System.out.println("Category: " + vehicle.getCategory());
        System.out.println("Daily Rate: LKR " + vehicle.getDailyrent());

        System.out.println("\n--- Rental Details ---");
        System.out.println("Rental Duration: " + days + " days");
        System.out.println("Total Km Used: " + totalKm + " km");

        System.out.println("\n--- Charges Breakdown ---");
        System.out.println("Base Rental Price: LKR " + base);
        System.out.println("Discount Applied: LKR " + discount);
        System.out.println("Extra Km Cost: LKR " + extraKmCost);
        System.out.println("Tax (" + taxRate + "%): LKR " + tax);
        System.out.println("Deposit Deducted: LKR " + deposit);
        System.out.println("Service Charge: LKR " + serviceCharge);

        System.out.println("\n-----------------------------------------------");
        System.out.println("Final Payable Amount (including service charges): LKR " + finalFee);
        System.out.println("=================================================\n");
    }
}


