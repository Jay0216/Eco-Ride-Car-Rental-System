public class Invoice {
    private String customerName;
    private int vehicleId;
    private String vehicleCategory;
    private int days;
    private int totalKm;
    private double finalFee;

    public Invoice(String customerName, int vehicleId, String vehicleCategory, int days, int totalKm, double finalFee) {
        this.customerName = customerName;
        this.vehicleId = vehicleId;
        this.vehicleCategory = vehicleCategory;
        this.days = days;
        this.totalKm = totalKm;
        this.finalFee = finalFee;
    }

    public void printInvoice() {
        System.out.println("\n=== Invoice ===");
        System.out.println("Customer: " + customerName);
        System.out.println("Vehicle ID: " + vehicleId + " | Category: " + vehicleCategory);
        System.out.println("Days: " + days + " | Total Km: " + totalKm);
        System.out.println("Final Fee: LKR " + finalFee);
        System.out.println("============================");
    }
}


