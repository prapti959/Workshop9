
/**
 * Write a description of class BankApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankApp
{

    public static void main(String[] args) {

        // Saving Account Object
        SavingAccount sa = new SavingAccount(101, "Prapti", 10000, 5);

        System.out.println("Saving Account Balance: " + sa.getBalance());
        sa.deposit(2000);
        System.out.println("Updated Balance: " + sa.getBalance());
        System.out.println("Interest Earned: " + sa.calculateInterest());

        System.out.println("--------------------------------");

        // Current Account Object
        CurrentAccount ca = new CurrentAccount(201, "Aarav", 5000, 3000);

        System.out.println("Current Account Balance: " + ca.getBalance());
        ca.deposit(1000);
        ca.withdraw(7000);
        System.out.println("Updated Balance: " + ca.getBalance());
    }
}
