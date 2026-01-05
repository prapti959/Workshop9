
/**
 * Write a description of class Car here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Car extends Vehicle
{
   int numberOfDoors;
   String fuel;
   
   public Car(int vehicleId,String brand,double basePrice,int numberOfDoors,String fuel){
       super(vehicleId,brand,basePrice);
       this.numberOfDoors=numberOfDoors;
       this.fuel=fuel;
   }
   double calculateFinalPrice()
   {
       return super.basePrice+super.calculateTax()+0.05*super.basePrice;
   }
   void displayinfo(){
       System.out.println("--Car Info--");
       System.out.println("VehicleId"+super.vehicleId);
       System.out.println("Brand"+super.brand);
       System.out.println("BasePrice"+super.basePrice);
       System.out.println("Numberofdoors"+this.numberOfDoors);
       System.out.println("Fuel Type"+this.fuel);
       
   }
}
