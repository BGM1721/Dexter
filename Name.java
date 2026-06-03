
import java.util.Scanner;

class Name {
    public static void main(String[] args) {
        Scanner Dexter = new Scanner(System.in);
        String name = Dexter.nextLine();
        int age = Dexter. nextInt();
        Dexter.nextLine(); // Consume the newline character left by nextInt()
        String address = Dexter.nextLine();
        System.out.println ("My Name is " + name);
        System.out.println("My Age is " + age);
        System.out.println("Im from " + address);
    
    }
}