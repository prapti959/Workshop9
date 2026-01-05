
/**
 * Write a description of class Main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Main
{
    public static void main(String[] args)
    {
        Vehicle v1=new Vehicle(1,"honda",1025638.890);
        Car c1=new Car(1,"honda",1025638.890,5,"petrol");
        Bike b1=new Bike(1,"honda",30000,320);
        c1.displayinfo();
        System.out.println("Tax: " + c1.calculateTax());
        System.out.println("Final Price: " + c1.calculateFinalPrice());

        System.out.println("--------------------------------");
        b1.display();
        System.out.println("Tax: " + b1.calculateTax());
        System.out.println("Final Price: " + b1.calculateFinalPrice());
        
    }
}