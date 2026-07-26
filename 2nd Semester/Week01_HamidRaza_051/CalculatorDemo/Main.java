public class Main {
    public static void main(String[] args) {
        Calculator casio=new Calculator();
        Calculator citizen=new Calculator(10,45);

        casio.setNum1(10);
        casio.setNum2(19);
System.out.println("====================");
      double f=casio.add(10, 17,12);
      System.out.println("Add:"+" "+f);
      double x=casio.sub(10, 12,13);
      System.out.println("Subtract" +" "+x);
       double c=casio.div(10,-14);
       System.out.println("Divison:"+" "+c);
      double d=casio.max(15, 18);
      System.out.println("Max:"+" "+d);
      double i=casio.min(15, 18);
      System.out.println("Min:"+" "+i);
      
System.out.println("==============================");
     double y= citizen.add(10, 3 ,67);
     System.out.println("Addition :"+" "+y);
     double z=citizen.sub(10, 12,15,34);
     System.out.println("Subtraction :"+" "+z);
     double l=citizen.multiply(10, 12,15,34);
     System.out.println("Multiply:"+" "+l);
     double r=citizen.div(10, 8);
     System.out.println("Division:"+" "+r);
     double n=citizen.div(10, 0);
     System.out.println("Division:"+" "+n);
      double m=citizen.max(10, 16);
     System.out.println("Max:"+" "+m);
      double k=citizen.min(10, 10);
     System.out.println("Min:"+" "+k);
     
     
     
     



    }
}
