package Rapido;

public class CabCustomerServiceTester {

    public static void main(String[] args) {
        CabCustomer customer1 = new CabCustomer(134, "Harsha", "Sanathnagar", "Rtcxroads", 5, "8790084607");

        cabCustomerService service = new cabCustomerService();
        service.addCabCustomer(customer1);
        System.out.println(service.printBill(customer1));

        CabCustomer customer2 = new CabCustomer(135, "John", "Area1", "Area2", 3, "8790084608");
        service.addCabCustomer(customer2);
        System.out.println(service.printBill(customer2));

        CabCustomer customer3 = new CabCustomer(136, "Smith", "Area3", "Area4", 6, "8790084607"); // Existing customer
        service.addCabCustomer(customer3);
        System.out.println(service.printBill(customer3));
    }
}
