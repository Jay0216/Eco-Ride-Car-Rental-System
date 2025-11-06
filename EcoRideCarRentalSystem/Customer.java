public abstract class Customer {
    
    protected String name;
    protected String contact;
    protected String email;

    public Customer(String name, String contact, String email) {
        this.name = name;
        this.contact = contact;
        this.email = email;
    }

    // Polymorphic method
    public abstract void getCustomerInfo();


    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    
}
