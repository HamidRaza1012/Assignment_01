public class Car {
  private int speed;
  private boolean isEngineOn;
  private double fuelLevel;
  private String direction;

  public Car() { // NULL CONSTRUCTOR
    this.speed = 0;
    this.isEngineOn = false;
    this.fuelLevel = 0;
    this.direction = "Straight";

  }
  // Parametized Constructor

  public Car(int speed, boolean isEngineOn, double fuelLevel, String direction) { // Parametized Constructor
    this.speed = speed;
    this.isEngineOn = isEngineOn;
    this.fuelLevel = fuelLevel;
    this.direction = direction;

  }

  // Setter

  public void setSpeed(int speed) {
    if (speed > 0) {
      this.speed = speed;
    } else {
      System.out.println("Speed Cannot be negative!");
    }

  }

  public void setFuelLevel(double fuelLevel) {
    if (fuelLevel > 0) {
      this.fuelLevel = fuelLevel;
    } else {
      System.out.println("Fuel Cannot be negative!");
    }

  }

  public void setEngine(boolean isEngineOn) {
    this.isEngineOn = isEngineOn;
  }

  public void setDirection(String direction) {
    this.direction = direction;
  }

  public void setSpeedFuelEngine(int speed, boolean isEngineOn, double fuelLevel, String direction) {
    if (speed > 0 && fuelLevel > 0) {
      this.speed = speed;
      this.fuelLevel = fuelLevel;
    } else {
      System.out.println("Speed and Fuel Cannot be negative!");
    }

    this.isEngineOn = isEngineOn;
    this.direction = direction;
  }

  // Getterr
  public int getSpeed() {
    return this.speed;
  }

  public boolean getEngine() {
    return this.isEngineOn;
  }

  public double getFuelLevel() {
    return this.fuelLevel;
  }

  public String getDirection() {
    return this.direction;

  }

  public void StartEngine() {
    if (isEngineOn && fuelLevel > 0) {
      System.out.println("Engine is already running!");
    } else {
      if (fuelLevel <= 0) {
        System.out.println("No fuel");
      } else {
        this.isEngineOn = true;
        System.out.println("Engine has Started!");
      }
    }

  }

  public void drive(int speed) {
    if (!isEngineOn) {
      System.out.println("Start the Engine First");
      return;
    }
    this.speed = speed;
  }

  public void MoveFast(int increase) {
    if (this.speed > 0 && fuelLevel > 0 && isEngineOn) {
      if (increase > 0) {
        this.speed = this.speed + increase;
      } else {
        System.out.println("increase should be greater than Zero");
      }
    }
  }

  public void moveSlow(int decrease) {
    if (!isEngineOn) {
      System.out.println("Engine is off.");
    } else if (fuelLevel <= 0) {
      System.out.println("No fuel.");
    } else if (decrease < 0) {
      System.out.println("Invalid speed.");
    } else if (decrease > speed) {
      System.out.println("Speed cannot be negative.");
    } else {
      speed -= decrease;
    }
  }

  public void moveLeft() {
    if (!isEngineOn) {
      System.out.println("Engine is Stopped!");
    } else {
      if (fuelLevel > 0 && speed > 0) {
        direction = "Left";
      }
    }
  }

  public void moveRight() {
    if (!isEngineOn) {
      System.out.println("Engine is Stopped!");
    } else {
      if (fuelLevel > 0 && speed > 0) {
        direction = "Right";
      }
    }
  }
 
  public void Horn(){
    System.out.println("Beep Beep!");
  }

  public void StopEngine() {
    if (isEngineOn && fuelLevel > 0) {
      this.speed = 0;
      this.isEngineOn = false;
      System.out.println("Engine has Stopped!");
    } else {
      System.out.println("Engine is Already Stopped!");
    }
  }
  // To Display All Atributes
  
  public void Display() {
    System.out.println("Speed :" + " " + this.speed);
    System.out.println("fuelLevel :" + " " + this.fuelLevel);
    System.out.println("EngineOn :" + " " + this.isEngineOn);
    System.out.println("Direction :" + " " + this.direction);

  }

}
