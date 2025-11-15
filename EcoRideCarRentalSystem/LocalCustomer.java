public class LocalCustomer extends Customer {
    private String NIC_no;

    public LocalCustomer(String name, String contact, String email, String NIC_no) {
        super(name, contact, email);
        this.NIC_no = NIC_no;
    }

    @Override
    public void getCustomerInfo() {
        System.out.println("Local Customer: " + name + " | NIC NO: " + NIC_no + " | Contact: " + contact + " | Email: " + email);
    }

    @Override
    public double applyCustomerAdjustment(double totalAmount) {
        
        // Apply a 2% service fee for local customers
        double serviceFee = totalAmount * 0.02;
        return totalAmount + serviceFee;
    }
    
}
