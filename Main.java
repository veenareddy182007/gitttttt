import java.util.Scanner;
class DivisionByZeroException extends Exception{
  public DivisionByZeroException(String message){
    super(message);
  }
}
public class Main{
  public static double divide(int a,int b)
             throws DivisonByZeroException{
    if(b==0){
      throw new DivisionByZeroException ("Error: Custom Exception - Division by Zero is not allolwed!");
}
}
return(double)a/b;
}
public static void main(String[]args){
  Scanner scanner=new Scanner(System.in);
try{
  System.out.println("Enter numerator(a):");
  int a=scanner.nextInt();
  System.out.println("Enter denominator (b):");
  int b=scanner.nextInt();
  double result=divide(a,b);
  System.out.println("Result:" +result);
}catch (DivisionByZeroException e){
   System.out.println(e.getMessage());
}finally{
   System.out.println("\n[finally block]Cleanup completed.Program execution ended.");  
   scanner.close();
}
}
}