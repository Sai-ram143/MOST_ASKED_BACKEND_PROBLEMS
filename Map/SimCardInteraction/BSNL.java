package SimCardInteraction;

public class BSNL implements SIMCardInterface {
    private String phoneNumber;
    private boolean active;

    public BSNL(String phoneNumber) 
    
    {
        this.phoneNumber = phoneNumber;
        this.active = false;
    }

    @Override
    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public String getNetworkProvider() {
        return "BSNL";
    }

    @Override
    public void activate() {
        active = true;
        System.out.println("BSNL SIM activated.");
    }

    @Override
    public void deactivate() {
        active = false;
        System.out.println("BSNL SIM deactivated.");
    }
}
