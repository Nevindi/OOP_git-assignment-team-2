public class App {
    public static void main(String[] args) throws Exception {
/* Question 01
01. Create a class Car 
02. Define attributes: brand, model, amountOfFuel (int). 
03. Set all to public. 
04. Create three public methods:  
05. brake: Method prints “Car is breaking” to the console.
06. *accelerate: The method decreases the amount of fuel by one.* 
07. If the fuel is more than 0, the method prints "Car is accelerating".
08. printData: method prints the brand, model and the amount of fuel to the console like this 
(if brand is Kia, model is Rio and amountOfFuel is 2):

 Brand: Kia
 Model: Rio
 Fuel: 2
 */


    }
}
//create class car app 
class Car{
//Define attributes: brand, model, amountOfFuel (int).   public String brand, model;
   public int amountOfFuel;

   // here i defined the method breake.(method 01 by Damith)
    public void brake(){
    System.out.println("Car is braking");
}
//in here i define  accelerate method.(method 02 by Damith)
    public void accelerate(){
    if(amountOfFuel > 0){
        amountOfFuel = amountOfFuel - 1;
    System.out.println("Car is accelerating");
    }
}
// print data method (method 03by damith)
 public void printData(){

        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Fuel: " + amountOfFuel);
    }
    
    public static void main(String[] args) throws Exception {
        // in here i called the method breake


    // here I create a new car object and set its properties
    Car myCar = new Car(); 
    myCar.brand = "Kia";
    myCar.model = "Rio";
    myCar.amountOfFuel = 2;
           
    
        myCar.printData();     // Call printData method
        myCar.brake();         // Call brake method
        myCar.accelerate();    // Call accelerate method
        
    }
    
  
}





