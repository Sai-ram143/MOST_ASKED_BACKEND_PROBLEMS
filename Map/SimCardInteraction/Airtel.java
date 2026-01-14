package SimCardInteraction;

public class Airtel implements SIMCardInterface {
    private String phoneNumber;
    private boolean active;

    public Airtel(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        this.active = false;
    }

    @Override
    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public String getNetworkProvider() {
        return "Airtel";
    }

    @Override
    public void activate() {
        active = true;
        System.out.println("Airtel SIM activated.");
    }

    @Override
    public void deactivate() {
        active = false;
        System.out.println("Airtel SIM deactivated.");
    }
}
