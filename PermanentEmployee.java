
/**
 * Write a description of class PermanentEmployee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PermanentEmployee extends Employees
{
    int houserentalallowance;
    int dearnessallowance;
    public PermanentEmployee(int EmployeeId,String name,double basicSalary,int houserentallowance,int dearnessallowance){
        super(EmployeeId,name,basicSalary);
        this.houserentalallowance=houserentalallowance;
        this.dearnessallowance=dearnessallowance;
        
    }
    double calculateTotalSalary(){
        double total=super.basicSalary+this.houserentalallowance+this.dearnessallowance+super.calculateBonus();
        return total;
    }
    
    
}