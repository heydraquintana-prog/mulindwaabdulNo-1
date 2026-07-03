public class Main {

    public static void main(String[] args) {

        Customer customer = new Customer("John");

        SavingsAccount s =
                new SavingsAccount("SA100",500000,5);

        CurrentAccount c =
                new CurrentAccount("CA200",200000,100000);

        customer.addAccount(s);
        customer.addAccount(c);

        s.deposit(100000);
        s.addInterest();

        c.withdraw(250000);

        customer.displayAccounts();

        System.out.println("Total Worth = "
                + customer.totalWorth());
    }
}