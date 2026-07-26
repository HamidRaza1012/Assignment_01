public class Main {

     public static void main(String[] args) {       
      Car bmw=new Car();   
      Car audi=new Car();
      Car supra=new Car(100, false, 200, "Straight");
      bmw.setSpeed(15);
      bmw.setDirection("Straight!");
      bmw.setEngine(false);
      bmw.setFuelLevel(100);          
      bmw.StartEngine(); 
      bmw.drive(10);
      bmw.MoveFast(36);
      bmw.Display();
      bmw.moveSlow(13);
      bmw.moveSlow(-12);  //Invalid Speed
      bmw.Display();
      bmw.moveLeft();
      bmw.Display();
      bmw.moveRight();
      bmw.Display();
      System.out.println("===============================");
      audi.StartEngine();
      audi.setFuelLevel(100);
      audi.Display();
      supra.StartEngine();
      supra.Display();
      supra.MoveFast(10);
      supra.Display();
      
      

     }
}