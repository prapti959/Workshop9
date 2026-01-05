
/**
 * Write a description of class ContractEmployee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ContractEmployee extends Employees
{
    int workingDays;
    public ContractEmployee(int EmployeeId,String name,double basicSalary,int workingDays)
    {
        super(EmployeeId,name,basicSalary);
        this.workingDays=workingDays;
    }
    double calculateTotalSalary()
    {
        double total=super.basicSalary*this.workingDays;
        return total;
    }
}