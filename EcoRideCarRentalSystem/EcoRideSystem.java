import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EcoRideSystem {

    private List<Customer> customers = new ArrayList<>();
    private List<Vehicle> vehicles = new ArrayList<>();
    private List<Reservation> reservations;
    private Scanner scanner;

    public EcoRideSystem() {
        customers = new ArrayList<>();
        vehicles = new ArrayList<>();
        reservations = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    // ---------- Main Menu ----------
    public void showMenu() {
        int choice;
        do {
            System.out.println("\n=== EcoRide Car Rental System ===");
            System.out.println("1. Customer Registration");
            System.out.println("2. Add Vehicle");
            System.out.println("3. View Available Vehicles");
            System.out.println("4. Make Reservation");
            System.out.println("5. View Reservations");
            System.out.println("6. Remove Vehicle");
            System.out.println("7. Search Reservations");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> registerCustomer();
                case 2 -> addVehicle();
                case 3 -> viewAvailableVehicles();
                case 4 -> makeReservation();
                case 5 -> viewReservations();
                case 6 -> removeVehicle();
                case 7 -> searchReservations();
                case 0 -> System.out.println("Exiting system. Goodbye!");
                default -> System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 0);
    }

    // ---------- Option 1: Register Customer ----------
    private void registerCustomer() {
        System.out.println("\n=== EcoRide Car Rental System ===");
        System.out.println("\n[Register Customer]");

        Scanner sc = new Scanner(System.in);

        System.out.println("\n=== EcoRide Car Rental System ===");
        System.out.println("[Register Customer]");

        System.out.println("Select customer type: 1. Local  2. Foreign");
        int type = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter contact number: ");
        String contact = sc.nextLine();
        System.out.print("Enter email: ");
        String email = sc.nextLine();

        


        // Polymorphism in action
        Customer customer;
        if (type == 1) {
           String NIC_no;

           while (true) {
             System.out.print("Enter NIC No: ");
             NIC_no = sc.nextLine();

             if (isValidNIC(NIC_no)) {
              break; // valid → exit loop
             } else {
              System.out.println("❌ Invalid NIC format! Enter again.");
              System.out.println("Valid formats: 9 digits + V/X  (ex: 911042754V)");
              System.out.println("                12 digits      (ex: 200400112778)");
             }
            }

            customer = new LocalCustomer(name, contact, email, NIC_no);

        } else {
            String passportnumber;

            while (true) {
             System.out.print("Enter passport number: ");
             passportnumber = sc.nextLine();

             if (isValidPassport(passportnumber)) {
              break;
             } else {
              System.out.println("❌ Invalid passport number! Try again.");
              System.out.println("Passport must be 5–9 characters (letters & digits only).");
             }
           }

           System.out.print("Enter Country: ");
           String country = sc.nextLine();

           customer = new ForeignCustomer(name, contact, email, passportnumber, country);
        }

        // Add to list
        customers.add(customer);
        System.out.println("Customer registered successfully!");

        // Polymorphic method call
        customer.getCustomerInfo();


        // Dummy code
        //System.out.println("→ Customer registration feature coming soon...");
    }

    // ---------- Option 2: Add Vehicle ----------
    private void addVehicle() {
        System.out.println("\n[Add Vehicle]");
        System.out.print("Enter Vehicle ID: ");
        int id = getIntInput();
        System.out.print("Enter Model Name: ");
        String modelname = scanner.nextLine();
        System.out.print("Enter Category (Compact Petrol / Hybrid / Electric / Luxury SUV): ");
        String category = scanner.nextLine();
        System.out.print("Enter Daily Rent: ");
        double dailyrent = getDoubleInput();

        Vehicle vehicle = new Vehicle(id, modelname, category, dailyrent);
        vehicles.add(vehicle);
        System.out.println("Vehicle added successfully!");

        
    }

    // ---------- Option 3: View Available Vehicles ----------
    private void viewAvailableVehicles() {
        System.out.println("\n[View Available Vehicles]");
        
        if (vehicles.isEmpty()) {
            System.out.println("No Vehicles found.");
            return;
        }

        for (Vehicle v : vehicles) {
                v.displayInfo();
        }
    }

    // ---------- Option 4: Make Reservation ----------
    private void makeReservation() {
     System.out.println("\n[Make Reservation]");

     System.out.print("Enter customer email: ");
     String email = scanner.nextLine();
     Customer customer = findCustomerByEmail(email);

    if (customer == null) {
        System.out.println("Customer not found. Please register first!");
        return;
    }

    System.out.print("Enter Vehicle ID to book: ");
    int id = getIntInput();
    Vehicle vehicle = findVehicleById(id);

    if (vehicle == null) {
        System.out.println("Vehicle not found!");
        return;
    }

    if (!vehicle.getStatus().equalsIgnoreCase("Available")) {
        System.out.println("Sorry, vehicle is not available!");
        return;
    }

    System.out.print("Enter number of rental days: ");
    int days = getIntInput();

    System.out.print("Enter total kilometers expected: ");
    int km = getIntInput();

    // ✅ New Part: ask for the scheduled start date
    System.out.print("Enter booking start date (YYYY-MM-DD): ");
    String dateInput = scanner.nextLine();

    LocalDate startDate;
    try {
        startDate = LocalDate.parse(dateInput);
    } catch (Exception e) {
        System.out.println("❌ Invalid date format! Use YYYY-MM-DD.");
        return;
    }

    // ✅ Create reservation with date (auto-ID inside Reservation constructor)
    Reservation reservation = new Reservation(customer, vehicle, days, km, startDate);

    // ✅ Validate booking rules (3 days advance & availability)
    if (!reservation.isValidReservation()) {
        System.out.println("⚠️ Reservation failed due to rule violation.");
        return;
    }

    reservation.calculateFinalFee();
    reservations.add(reservation);
    vehicle.setStatus("Reserved");

    reservation.generateInvoice();
    System.out.println("✅ Reservation completed successfully!");
}

    // ---------- Option 5: View Reservations ----------
    private void viewReservations() {

        System.out.println("\n[All Reservations]");
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }

        for (Reservation r : reservations) {
            r.displayReservation();
        }
        
    }


    // ---------- Helper Methods ----------
    private Customer findCustomerByEmail(String email) {
        for (Customer c : customers) {
            if (c.getEmail().equalsIgnoreCase(email)) return c;
        }
        return null;
    }

    private Vehicle findVehicleById(int id) {
        for (Vehicle v : vehicles) {
            if (v.getId() == id) return v;
        }
        return null;
    }



    private int getIntInput() {
        while (true) {
            try {
                int num = Integer.parseInt(scanner.nextLine());
                return num;
            } catch (Exception e) {
                System.out.print("Invalid input. Enter again: ");
            }
        }
    }

    private double getDoubleInput() {
        while (true) {
            try {
                double num = Double.parseDouble(scanner.nextLine());
                return num;
            } catch (Exception e) {
                System.out.print("Invalid input. Enter again: ");
            }
        }
    }


    private void removeVehicle() {
        System.out.println("\n[Remove Vehicle]");
        System.out.print("Enter Vehicle ID to remove: ");
        int id = getIntInput();

        Vehicle vehicle = findVehicleById(id);
        if (vehicle == null) {
            System.out.println("⚠️ Vehicle not found!");
            return;
        }

        vehicles.remove(vehicle);
        System.out.println("✅ Vehicle removed successfully!");
    }


    public void searchReservations(){
     System.out.println("\n[Search Reservation]");
     System.out.println("Search by: 1. Reservation ID  2. Customer Name");
     int option = getIntInput();
      // consume newline

     boolean found = false;

     if (option == 1) {
        System.out.print("Enter Reservation ID (e.g., R1001): ");
        String rid = scanner.nextLine();

        for (Reservation r : reservations) {
            if (r.getReservationId().equalsIgnoreCase(rid)) {
                r.displayReservation();
                found = true;
                break;
            }
        }
     } else if (option == 2) {
        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine();

        for (Reservation r : reservations) {
            if (r.getCustomer().getName().equalsIgnoreCase(name)) {
                r.displayReservation();
                found = true;
            }
        }
     }

     if (!found) {
        System.out.println("❌ No matching reservation found!");
     }
    }

    private boolean isValidNIC(String nic) {
      return nic.matches("^[0-9]{9}[VvXx]$") || nic.matches("^[0-9]{12}$");
    }

    private boolean isValidPassport(String passport) {
      return passport.matches("^[A-Za-z0-9]{5,9}$");
    }



    // ---------- Main ----------
    public static void main(String[] args) {
        EcoRideSystem system = new EcoRideSystem();
        system.showMenu();
    }
}


