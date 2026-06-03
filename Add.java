import java.util.Scanner;
class add{  
    public static void main(String[] args) 
    {   
        Scanner J = new Scanner(System.in);
        String name = J.nextLine();
        int marks = J.nextInt();
        String department = J.nextLine();
J.nextLine(); // Consume the newline character left by nextInt()
        System.out.println("My Name is" + name);
        System.out.println("My mark is" + marks/100.0*100 + "%");
        System.out.println("My department is" + department);
      
    }    
}