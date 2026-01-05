
/**
 * Write a description of class CollegeApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CollegeApp
{

    public static void main(String[] args) {

        // Teacher object
        Teacher t = new Teacher(1, "Prapti", 40000, "Math", 20000);
        System.out.println("Teacher Annual Salary: " + t.calculateAnnualSalary());

        // Staff object
        Staff s = new Staff(2, "Aarav", 0, 160, 500);
        System.out.println("Staff Salary: " + s.calculateSalary());

        // Print static college name
        System.out.println("College Name: " + Person.collegeName);
    }
}
