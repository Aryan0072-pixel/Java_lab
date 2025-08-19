import java.util.Scanner;
class student{
    int sp=590028005;
    String n="Aryan";
    void display()
        {
            System.out.println("my sap id is:"+sp+" and my name is:"+n );
        }
        void details()
        {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the first number:");
            int x=sc.nextInt();
            System.out.println("Enter the second number:");
            int y=sc.nextInt();
            int sum= x+y;
            System.out.println("The sum is:"+ sum);

        }
    public static void main(String args[]){
        student s1= new student();
        s1.display();
        s1.details();
    }
}