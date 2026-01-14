package SimCardInteraction;

public interface SIMCardInterface 
{
    String getPhoneNumber();
    String getNetworkProvider();
    void activate();
    void deactivate();
}
