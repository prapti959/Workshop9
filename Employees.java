
/**
 * Write a description of class Employees here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Employees
{
   int EmployeeId;
   String name;
   double basicSalary;
     public Employees(int EmployeeId,String name,double basicSalary) 
    { 
        this.EmployeeId=EmployeeId;
        this.name=name;
        this.basicSalary=basicSalary;
    } 
    public void displayEmployee()
    {
        System.out.println("Employee Id: "+ this.EmployeeId);
        System.out.println("Name : "+ this.name);
        System.out.println("Basic Salary: "+ this.basicSalary); 
        System.out.println("Bonus:"+calculateBonus());
    }
    public double calculateBonus()
    {
       return 0.10*this.basicSalary; 
    }
    
}