public class Mobile {
    String brand;
    int price;
    void greeting()
    {
        System.out.println("Welcome to Mobile World");
    }
    void dummy()
    {
        System.out.println("This is a dummy method");
    }
    public static void main(String[] args) {
        Mobile m1 = new Mobile();
        m1.brand = "Apple";
        m1.price = 1000;
        System.out.println(m1.brand);
        System.out.println(m1.price);{
            m1.greeting();
            m1.dummy();
        }
    }
}