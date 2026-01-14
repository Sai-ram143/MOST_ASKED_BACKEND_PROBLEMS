package SimCardInteraction;

public class Jio implements SIMCardInterface {
    private String phoneNumber;
    private boolean active;

    public Jio(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        this.active = false;
    }

    @Override
    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public String getNetworkProvider() {
        return "Jio";
    }

    @Override
    public void activate() {
        active = true;
        System.out.println("Jio SIM activated.");
    }

    @Override
    public void deactivate() {
        active = false;
        System.out.println("Jio SIM deactivated.");
    }
}
