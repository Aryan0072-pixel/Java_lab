import java.util.Scanner;
public class d {
    public static void main(String args[])
{
    Scanner obj=new Scanner(System.in);
    System.out.println("Enter a number");
    int n=obj.nextInt();
    while(n>0){
        int r=n%10;
        System.out.println("the digit is: "+r);
        n=n/10; 
    }
}    
}
