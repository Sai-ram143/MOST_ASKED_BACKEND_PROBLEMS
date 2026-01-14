package Rapido;

import java.util.ArrayList;

public class cabCustomerService {
    private ArrayList<CabCustomer> cabCustomersList;

    // Constructor to initialize the list
    public cabCustomerService() {
        this.cabCustomersList = new ArrayList<>();
    }

    public void addCabCustomer(CabCustomer ob) {
        cabCustomersList.add(ob);
        System.out.println("Customer added: " + ob.getCustomerName() +" Booked the cab");
    }

    public boolean isFirstCustomer(CabCustomer ob) {
        for (CabCustomer customer : cabCustomersList) {
            if (customer.getPhone().equals(ob.getPhone())) {
                return false;
            }
        }
        return true;
    }

    public int calculateBill(CabCustomer ob) {
        if (isFirstCustomer(ob)) {
            return 0;
        } else if (ob.getDistance() <= 4) {
            return 80;
        } else {
            return 80 + 6 * (ob.getDistance() - 4);
        }
    }

    public String printBill(CabCustomer ob) {
        int bill = calculateBill(ob);
        return ob.getCustomerName() + " Please pay your bill of Rs." + bill;
    }
}
