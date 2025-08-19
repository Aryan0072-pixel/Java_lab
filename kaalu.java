import java.util.Scanner;
public class kaalu {
    public static void main(String args[]){
        try (Scanner obj = new Scanner(System.in)) {
        
        System.out.println("Enter first number:");
        int a=obj.nextInt();
        System.out.println("Enter second number:");
        int b=obj.nextInt();
        int sum=a+b;
        System.out.println("The sum is :"+sum);
        }
        
    }
}
