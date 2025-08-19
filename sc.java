import java.util.Scanner;
public class sc {
    public static void main(String[] args) {
        
        System.out.println("enter the details:");
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the sap id:");
        String sp=sc.nextLine();

        System.out.println("Enter the Batch:");
        String batch=sc.nextLine();
        
        System.out.println("Enter the name:");
        String n=sc.nextLine();

        System.out.println("Enter the program:");
        String prog=sc.nextLine();

        System.out.println("the name is:"+ n);
        System.out.println("the sap id is:"+ sp);
        System.out.println("the batch is:"+ batch);
        System.out.println("the program is:"+ prog);
        


    }
    
}
