
/**
 * Write a description of class Bike here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Bike extends Vehicle
{
   int engineCapacity;
    public Bike(int vehicleId,String brand,double basePrice,int engineCapacity){
        super(vehicleId,brand,basePrice);
        this.engineCapacity=engineCapacity;
    }
    double calculateFinalPrice(){
      return super.basePrice+super.calculateTax();  
        
    }
    void display(){
        System.out.println("--Bike Info--");
        System.out.println("VehicleId"+super.vehicleId);
        System.out.println("Brand"+super.brand);
        System.out.println("BasePrice"+super.basePrice);
        System.out.println("EngineCapacity"+this.engineCapacity);
    }
    
}
