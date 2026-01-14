package SimCardInteraction;

public class Main {
    public static void main(String[] args) {
        Jio jioSIM = new Jio("1234567890");
        Airtel airtelSIM = new Airtel("0987654321");
        BSNL bsnlSIM = new BSNL("1122334455");

        MobilePhone mobilePhone = new MobilePhone();

        mobilePhone.insertSIM(jioSIM);
        mobilePhone.makeCall("1111111111");
        mobilePhone.sendText("1111111111", "Hello from Jio");

        mobilePhone.removeSIM();

        mobilePhone.insertSIM(airtelSIM);
        mobilePhone.makeCall("2222222222");
        mobilePhone.sendText("2222222222", "Hello from Airtel");

        mobilePhone.removeSIM();

        mobilePhone.insertSIM(bsnlSIM);
        mobilePhone.makeCall("3333333333");
        mobilePhone.sendText("3333333333", "Hello from BSNL");
    }
}
