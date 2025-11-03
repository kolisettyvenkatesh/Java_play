package lib.Arrays;
import java.util.ArrayList;

record Customer1(String name, ArrayList<Double> transactions) {

    public Customer1(String name, double initialDeposit) {
        this(name.toUpperCase(),
                new ArrayList<Double>(500));
        transactions.add(initialDeposit);
    }
}

public class AutoboxingSample {

    public static void main(String[] args) {

        Customer1 bob = new Customer1("Bob S", 1000.0);
        System.out.println(bob);

        Bank1 bank1 = new Bank1("Chase");
        bank1.addNewCustomer("Jane A", 500.0);
        System.out.println(bank1);

        bank1.addTransaction("Jane A", -10.25);
        bank1.addTransaction("jane A", -75.01);
        bank1.printStatement("Jane a");

        bank1.addNewCustomer("bob s", 25);
        bank1.addTransaction("Bob S", 100);
        bank1.printStatement("Bob S");

    }

}

class Bank1 {

    private String name;
    private ArrayList<Customer1> customer1s = new ArrayList<>(5000);

    public Bank1(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Bank{" +
                "name='" + name + '\'' +
                ", customers=" + customer1s +
                '}';
    }

    private Customer1 getCustomer(String customerName) {

        for (var customer : customer1s) {
            if (customer.name().equalsIgnoreCase(customerName)) {
                return customer;
            }
        }
        System.out.printf("Customer (%s) wasn't found %n", customerName);

        return null;
    }

    public void addNewCustomer(String customerName, double initialDeposit) {

        if (getCustomer(customerName) == null) {
            Customer1 customer1 = new Customer1(customerName, initialDeposit);
            customer1s.add(customer1);
            System.out.println("New Customer added: " + customer1);
        }
    }

    public void addTransaction(String name, double transactionAmount) {

        Customer1 customer1 = getCustomer(name);
        if (customer1 != null) {
            customer1.transactions().add(transactionAmount);
        }
    }

    public void printStatement(String customerName) {

        Customer1 customer1 = getCustomer(customerName);
        if (customer1 == null) {
            return;
        }

        System.out.println("-".repeat(30));
        System.out.println("Customer Name: " + customer1.name());
        System.out.println("Transactions:");
        for (double d : customer1.transactions()) {  // unboxing
            System.out.printf("$%10.2f (%s)%n", d, d < 0 ? "debit" : "credit");
        }

    }

}