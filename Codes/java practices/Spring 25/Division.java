import java.util.InputMismatchException;
import java.util.Scanner;

class DivideByZeroException extends Exception {
    public DivideByZeroException(String message) {
        super(message);
    }
}

public class Division {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try{
            int a = sc.nextInt();
            int b = sc.nextInt();
            System.out.println("Input is correct.");
            
            try{
                if(b==0){
                    throw new DivideByZeroException(
                        "Custom Exception: Divison by zero is not allowed."
                    );
                }
                System.out.println("Result: "+a/b);
            }

            catch(DivideByZeroException e){
                System.out.println(e.getMessage());
            }
        }

        catch(InputMismatchException e){
            System.out.println("Invalid input! Please enter integers only.");
        }
        finally{
            System.out.println("Program terminated.");
        }
    }
}
