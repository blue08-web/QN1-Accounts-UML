public class BankDemo {
    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount("SA001", 100000, 5);
        CurrentAccount ca = new CurrentAccount("CA001", 50000, 20000);

        sa.deposit(20000);
        sa.withdraw(10000);
        sa.addInterest();

        ca.withdraw(60000); // dips into overdraft

        Customer koire = new Customer("koire");
        koire.addAccount(sa);
        koire.addAccount(ca);

        System.out.println(sa.generateStatement());
        System.out.println(ca.generateStatement());
        System.out.println("Total worth: " + koire.totalWorth());
    }
}
