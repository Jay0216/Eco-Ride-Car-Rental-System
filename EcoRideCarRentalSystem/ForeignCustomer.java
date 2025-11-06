public class ForeignCustomer extends Customer {
    private int passportnumber;

    private String country;

    public ForeignCustomer(String name, String contact, String email, int passportnumber, String country) {
        super(name, contact, email);
        this.passportnumber = passportnumber;
        this.country = country;
    }

    @Override
    public void getCustomerInfo() {
        System.out.println("Foreign Customer: " + name + " | Passport: " + passportnumber + " | Contact: " + contact + " | Email: " + email + "Country: " + country);
    }

}
