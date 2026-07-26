
public class Calculator {

    private double num1;
    private double num2;
 

    public Calculator(){   // Null Constructor
        this.num1=0;
        this.num2=0;
    }

    public Calculator(double num1, double num2){   //Parametize Constructor 
      this.num1=num1;
      this.num2=num2;
    } 

    //Setter

    public void setNum1(double num1){
      this.num1=num1;
    }

    public void setNum2(double num2){
        this.num2=num2;
    }

    public void setNum1Num2(double num1,double num2){
      this.num1=num1;
      this.num2=num2;
    }

    //Getter 
    public double getNum1(){
         return this.num1;
    }

    public double getNum2(){
        return this.num2;
    }

    // Add
    public double add(double ...num){
    double sum=0;
        for(int i=0; i<num.length; i++){
            sum+=num[i];
        }

        return sum;
    }


    // Subtract
    public double sub(double ...num){
         double sub=num[0];
       for(int i=1; i <num.length; i++){             
        sub=sub-num[i]; 
       }
      return sub;
    }

    //Division
    public double div(double num1,double num2){
        this.num1=num1;
        this.num2=num2;
        if(this.num2==0){
            System.out.println("Cannot divided by zero");
            return 0;
        }else{
        return this.num1/this.num2;
        }
    }

    //Multiply 
    public double multiply(double ...num){
        double mul=num[0];
       for(int i=1; i<num.length; i++){
        mul=mul*num[i];
    }

        return mul;
    }
  
    public double average(double ...num){        
        double sum=0;
        for(double s :num){
            sum+=s;
        }

        return sum/num.length;
    
    }

    //Max
    public double max(double a,double b){
        this.num1=a;
        this.num2=b;
        if(this.num1 >this.num2){
            return num1;
        }else if(this.num2> this.num1){
            return this.num2;
        }
        else{
            System.out.println(this.num1+" "+"and"+" "+this.num2+" "+"are  equal");
            return 0;
        }
    }

    // minimum
    public double min(double num1,double num2){
        this.num1=num1;
        this.num2=num2;
        if(num1 < num2){
            return num1;
        }else if(num2 < num1){
            return num2;
        }else{
            System.out.println(num1+" "+"and"+" "+num2+" "+"are  equal");
            return 0;
        }
    }


   public void Display(){
    System.out.println("Num1 :"+" "+num1+" "+"Num2 :"+" "+num2);
   }


    
    
}
