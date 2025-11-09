/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cars;


public class Cars {

    String brand;
    int speed;
    static int baseRent = 500;

   
    public Cars(){
    brand = "Unknown";
    speed = 0;
    }

    public Cars(String theBrand, int theSpeed) {
    brand = theBrand;
    speed = theSpeed;
    }

    
    public void displayInfo(){
    
    System.out.println("CarBrand: " + brand + ", Speed: " + speed + "km/h");
    }
    
    public void accelerate( int increase){
    
    speed = speed + increase;
    System.out.println(brand + " accelerated by" + increase + "new speed is "+ speed );
    }
    
    public void brake(int decrease){
    
    speed = speed - decrease;
    System.out.println(brand + " slowed down by" + decrease + "new speed is "+ speed );
    }    
    
    public boolean isMoving(){
    
    System.out.println(speed>0);
    return speed> 0;}

    
    public void increaseBaseRent (){
    
    baseRent = baseRent +100; 
    System.out.println("Base rent increase by 100. New Rent" + baseRent);
    }
    
    public static void explainRentPolicy(){
    
    System.out.println("Rental policy: Base rent increased by R100 each time the car is");
    }
    
        

  
    
    
    public static void main(String[] args) {
       
       Cars car1 = new Cars();
       Cars car2 = new Cars("Toyota", 50);
       Cars car3 = new Cars("Honda", 20);
       
       
       car1.displayInfo();
       car2.displayInfo();
       car2.displayInfo();


       car1.accelerate(45);
       car2.brake(8);

       car1.isMoving();
       car2.isMoving();
       car3.isMoving();


       Cars.explainRentPolicy();

       car1.increaseBaseRent();
       car2.increaseBaseRent();
       car3.increaseBaseRent();
        
    }
}


    

