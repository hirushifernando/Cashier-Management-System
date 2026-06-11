public class Customer {

    private String FirstName;
    private String LastName;
    private int BurgersRequired;



    public Customer(String FirstName, String LastName, int BurgersRequired){
        this.FirstName = FirstName;
        this.LastName = LastName;
        this.BurgersRequired = BurgersRequired;

    }

    public String getFirstName() {
        return this. FirstName;
    }

    public String getLastName() {
        return this.LastName;
    }

    public int getBurgersRequired() {
        return this.BurgersRequired;
    }

}
