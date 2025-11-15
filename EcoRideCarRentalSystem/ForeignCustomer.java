public class ForeignCustomer extends Customer {
    private String passportnumber;

    private String country;

    public ForeignCustomer(String name, String contact, String email, String passportnumber, String country) {
        super(name, contact, email);
        this.passportnumber = passportnumber;
        this.country = country;
    }

    @Override
    public void getCustomerInfo() {
        System.out.println("Foreign Customer: " + name + " | Passport: " + passportnumber + " | Contact: " + contact + " | Email: " + email + " | Country: " + country);
    }

    @Override
    public double applyCustomerAdjustment(double totalAmount) {
        // Apply a 5% service fee for foreign customers
        double serviceFee = totalAmount * 0.05;
        return totalAmount + serviceFee;
    }

}
