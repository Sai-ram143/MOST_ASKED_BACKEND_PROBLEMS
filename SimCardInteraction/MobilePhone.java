package SimCardInteraction;

public class MobilePhone implements MobilePhoneInterface {
    private SIMCardInterface currentSIM;

    @Override
    public void insertSIM(SIMCardInterface sim) {
        if (currentSIM != null) {
            System.out.println("Removing current SIM: " + currentSIM.getNetworkProvider());
            currentSIM.deactivate();
        }
        currentSIM = sim;
        currentSIM.activate();
        System.out.println("Inserted SIM: " + currentSIM.getNetworkProvider());
    }

    @Override
    public void removeSIM() {
        if (currentSIM != null) {
            currentSIM.deactivate();
            System.out.println("Removed SIM: " + currentSIM.getNetworkProvider());
            currentSIM = null;
        } else {
            System.out.println("No SIM to remove.");
        }
    }

    @Override
    public void makeCall(String phoneNumber) {
        if (currentSIM != null && currentSIM.getPhoneNumber() != null) {
            System.out.println("Calling " + phoneNumber + " using " + currentSIM.getNetworkProvider() + " SIM");
        } else {
            System.out.println("No SIM card inserted or SIM is inactive.");
        }
    }

    @Override
    public void sendText(String phoneNumber, String message) {
        if (currentSIM != null && currentSIM.getPhoneNumber() != null) {
            System.out.println("Sending text to " + phoneNumber + " using " + currentSIM.getNetworkProvider() + " SIM: " + message);
        } else {
            System.out.println("No SIM card inserted or SIM is inactive.");
        }
    }
}
