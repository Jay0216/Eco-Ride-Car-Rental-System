public class Invoice {

    // Customer info
    private String customerName;

    // Vehicle info
    private int vehicleId;
    private String modelName;
    private String category;
    private double dailyRent;

    // Rental details
    private int days;
    private int totalKm;

    // Fee breakdown
    private double base;
    private double discount;
    private double extraKmCost;
    private double taxRate;
    private double tax;
    private double deposit;
    private double serviceCharge;
    private double finalFee;

    public Invoice(
            String customerName,
            int vehicleId,
            String modelName,
            String category,
            double dailyRent,
            int days,
            int totalKm,
            double base,
            double discount,
            double extraKmCost,
            double taxRate,
            double tax,
            double deposit,
            double serviceCharge,
            double finalFee
    ) {
        this.customerName = customerName;
        this.vehicleId = vehicleId;
        this.modelName = modelName;
        this.category = category;
        this.dailyRent = dailyRent;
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

        System.out.println("Customer Name : " + customerName);

        System.out.println("\n--- Vehicle Details ---");
        System.out.println("Car ID: " + vehicleId);
        System.out.println("Model: " + modelName);
        System.out.println("Category: " + category);
        System.out.println("Daily Rate: LKR " + dailyRent);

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



