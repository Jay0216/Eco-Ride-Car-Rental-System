public class LocalCustomer extends Customer {
    private int NIC_no;

    public LocalCustomer(String name, String contact, String email, int NIC_no) {
        super(name, contact, email);
        this.NIC_no = NIC_no;
    }

    @Override
    public void getCustomerInfo() {
        System.out.println("Local Customer: " + name + " | NIC NO: " + NIC_no + " | Contact: " + contact + " | Email: " + email);
    }
    
}
