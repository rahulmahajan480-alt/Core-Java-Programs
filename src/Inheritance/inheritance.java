package Inheritance;
/*
    # In this example we can understand how inheritance works with their field and methods.
 */
//parent class or derived class or super class
class card{
    // instance field
    long cardNumber;
    int cvv;
    String cardHolderName;
    String expDate;
    double balance;

    // instance method
    void swipe(){
        System.out.println("swipe the card");
    }
}

// Create a credit card class
class creditCard extends card{
    int creadLimit;
    void payBill(){
        System.out.println("pay credit card bill");
    }
}
// create a debit class which inherit card class
class debitCard extends card{
    double debitBalance;
}
public class inheritance {
    static void main(String[] args) {
        // now create a Credit card class object

        creditCard cc = new creditCard();
        cc.cardNumber = 1234567891234567L;
        cc.cvv = 258;
        cc.cardHolderName = "Samsung";
        cc.expDate = "2027-10-20";
        cc.balance = 25000;
        cc.creadLimit = 1000;

        cc.swipe();
        cc.payBill();

        // create a debit class object
        debitCard dc = new debitCard();
        dc.debitBalance = 5000000;
        dc.swipe();

    }
}
