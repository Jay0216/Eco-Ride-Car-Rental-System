import java.time.LocalDate;

public class Reservation {
    private static int idCounter = 1000; // static counter to auto-generate IDs
    private final String reservationId;  // unique ID for each reservation
    private Customer customer;
    private Vehicle vehicle;
    private int days;
    private int totalKm;
    private double finalFee;
    private static final double DEPOSIT = 5000;

    // Detailed breakdown
    private double base;
    private double discount;
    private double extraKmCost;
    private double tax;
    private double taxRate;
    private double totalBeforeAdjustment;

    private Invoice invoice;

    private LocalDate bookingDate;   // ✅ date when the booking was made
    private LocalDate startDate; 
    private double serviceCharge;

    public Reservation(Customer customer, Vehicle vehicle, int days, int totalKm, LocalDate startDate) {
        this.reservationId = "R" + (++idCounter);
        this.customer = customer;
        this.vehicle = vehicle;
        this.days = days;
        this.totalKm = totalKm;
        this.bookingDate = LocalDate.now();
        this.startDate = startDate;
    }

    public void calculateFinalFee() {
        base = vehicle.getDailyrent() * days;
        taxRate = getTaxRate(vehicle.getCategory());
        int freeKm = getFreeKm(vehicle.getCategory());
        double extraCharge = getExtraKmCharge(vehicle.getCategory());
        extraKmCost = 0;

        if (totalKm > freeKm * days) {
            extraKmCost = (totalKm - (freeKm * days)) * extraCharge;
        }

        discount = (days >= 7) ? 0.10 * base : 0;
        double subtotal = base - discount + extraKmCost;
        tax = subtotal * (taxRate / 100);
        totalBeforeAdjustment = subtotal + tax - DEPOSIT;

        // 🔹 Apply polymorphic customer service charge adjustment
        double adjustedAmount = customer.applyCustomerAdjustment(totalBeforeAdjustment);
        serviceCharge = adjustedAmount - totalBeforeAdjustment;  // Extract service fee
        finalFee = adjustedAmount;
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
        invoice = new Invoice(
          customer.getName(),
          vehicle.getId(),
          vehicle.getModelName(),
          vehicle.getCategory(),
          vehicle.getDailyrent(),
          days,
          totalKm,
          base,
          discount,
          extraKmCost,
          taxRate,
          tax,
          DEPOSIT,
          serviceCharge,
          finalFee
        );
        
        invoice.printInvoice();
    }

    public boolean isValidReservation() {
    // Rule 1: Vehicle must be available
     

    // Rule 2: Must book at least 3 days in advance
     LocalDate minAllowedDate = bookingDate.plusDays(3);
     if (startDate.isBefore(minAllowedDate)) {
        System.out.println("❌ You must schedule your booking at least 3 days in advance.");
        return false;
     }

    // Rule 3: Ensure base customer & vehicle details are valid
     if (customer == null || vehicle == null) {
        System.out.println("❌ Invalid reservation details.");
        return false;
     }

     // Passed all checks ✅
     return true;
    }


    //public void displayReservation() {
        //System.out.println("Customer: " + customer.getName() + " | Vehicle ID: " + vehicle.getId() +
                           //" | Days: " + days + " | Km: " + totalKm + " | Final Fee: LKR " + finalFee);
    //}

    public void displayReservation() {
     System.out.println("Reservation ID: " + reservationId +
                       " | Customer: " + customer.getName() +
                       " | Vehicle ID: " + vehicle.getId() +
                       " | Days: " + days +
                       " | Km: " + totalKm +
                       " | Final Fee: LKR " + finalFee);
    }

    public String getReservationId() {
     return reservationId;
    }

    public Customer getCustomer() {
     return customer;
    }

}


