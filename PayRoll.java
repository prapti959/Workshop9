
/**
 * Write a description of class PayRoll here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PayRoll
{
    public static void main(String[] args) {
        PermanentEmployee pe =new PermanentEmployee(101, "Prapti", 30000, 5000, 4000);pe.displayEmployee();
        System.out.println("Total Salary: " + pe.calculateTotalSalary());
        System.out.println("-----------------------------");
        ContractEmployee ce = new ContractEmployee(201, "Aarav", 1200, 22);ce.displayEmployee();
        System.out.println("Total Salary: " + ce.calculateTotalSalary());
    }
}

