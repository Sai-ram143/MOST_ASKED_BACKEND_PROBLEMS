package SimCardInteraction;

public interface MobilePhoneInterface 
{
	
    void insertSIM(SIMCardInterface sim);
    void removeSIM();
    void makeCall(String phoneNumber);
    void sendText(String phoneNumber, String message);
    
    
}
