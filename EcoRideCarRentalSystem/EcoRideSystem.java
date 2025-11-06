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

            System.out.print("Enter NIC No: ");
            int NIC_no = sc.nextInt();
            //check the customer is already registered
            customer = new LocalCustomer(name, contact, email, NIC_no);
        } else {

            //check the customer is already registered
            System.out.print("Enter passportnumber: ");
            int passportnumber = sc.nextInt();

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
        
        System.out.println("\n[Available Vehicles]");
        for (Vehicle v : vehicles) {
            if (v.getStatus().equalsIgnoreCase("Available")) {
                v.displayInfo();
            }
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

        Reservation reservation = new Reservation(customer, vehicle, days, km);
        reservation.calculateFinalFee();

        reservations.add(reservation);
        vehicle.setStatus("Reserved");

        reservation.generateInvoice();
        System.out.println("Reservation completed successfully!");
        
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

    // ---------- Main ----------
    public static void main(String[] args) {
        EcoRideSystem system = new EcoRideSystem();
        system.showMenu();
    }
}


