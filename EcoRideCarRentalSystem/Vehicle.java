public class Vehicle {
    private int id;
    private String modelname;
    private String category;
    private double dailyrent;
    private String status;

    public Vehicle(int id, String modelname, String category, double dailyrent) {
        this.id = id;
        this.modelname = modelname;
        this.category = category;
        this.dailyrent = dailyrent;
        this.status = "Available";
    }

    public int getId() {
        return id;
    }

    public String getCategory() {
        return category;
    }

    public double getDailyrent() {
        return dailyrent;
    }

    public String getModelName(){
        return modelname;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayInfo() {
        System.out.println("ID: " + id + " | Model: " + modelname + " | Category: " + category + " | Daily Rent: LKR " + dailyrent + " | Status: " + status);
    }
}

