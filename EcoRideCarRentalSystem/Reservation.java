public class Reservation {
    private Customer customer;
    private Vehicle vehicle;
    private int days;
    private int totalKm;
    private double finalFee;
    private static final double DEPOSIT = 5000;
    // Composition: each Reservation owns one Invoice
    private Invoice invoice;


    public Reservation(Customer customer, Vehicle vehicle, int days, int totalKm) {
        this.customer = customer;
        this.vehicle = vehicle;
        this.days = days;
        this.totalKm = totalKm;
    }

    public void calculateFinalFee() {
        double base = vehicle.getDailyrent() * days;
        double taxRate = getTaxRate(vehicle.getCategory());
        int freeKm = getFreeKm(vehicle.getCategory());
        double extraCharge = getExtraKmCharge(vehicle.getCategory());
        double extraKmCost = 0;

        if (totalKm > freeKm * days) {
            extraKmCost = (totalKm - (freeKm * days)) * extraCharge;
        }

        double discount = (days >= 7) ? 0.10 * base : 0;
        double subtotal = base - discount + extraKmCost;
        double tax = subtotal * (taxRate / 100);
        finalFee = subtotal + tax - DEPOSIT;

        
    }

    private double getTaxRate(String cat) {
        return switch (cat.toLowerCase()) {
            case "compact petrol" -> 10;
            case "hybrid" -> 12;
            case "electric" -> 8;
            case "luxury suv" -> 15;
            default -> 10;
        };
    }

    private int getFreeKm(String cat) {
        return switch (cat.toLowerCase()) {
            case "compact petrol" -> 100;
            case "hybrid" -> 150;
            case "electric" -> 200;
            case "luxury suv" -> 250;
            default -> 100;
        };
    }

    private double getExtraKmCharge(String cat) {
        return switch (cat.toLowerCase()) {
            case "compact petrol" -> 50;
            case "hybrid" -> 60;
            case "electric" -> 40;
            case "luxury suv" -> 75;
            default -> 50;
        };
    }

    public void generateInvoice() {
     // Create a new Invoice object by passing all necessary data
     invoice = new Invoice(
        customer.getName(),
        vehicle.getId(),
        vehicle.getCategory(),
        days,
        totalKm,
        finalFee
     );

      // Delegate the printing/displaying to the Invoice class
     invoice.printInvoice();
    }


    public void displayReservation() {
        System.out.println("Customer: " + customer.getName() + " | Vehicle ID: " + vehicle.getId() + " | Days: " + days + " | Km: " + totalKm + " | Final Fee: LKR " + finalFee);
    }
}

