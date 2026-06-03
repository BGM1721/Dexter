public class Store{
void getsoap(int money)
{
    System.out.println(money);
    System.out.println("Soap Purchased");
}
void getperfume (int money)
{
    System.out.println(money);
    System.out.println("Perfume Purchased");
}
void getshampoo (int money)
{
    System.out.println(money);
    System.out.println("Shampoo Purchased");
}
public static void main(String[] args) {
    Store obj1 = new Store();
    Store obj2 = new Store();
    Store obj3 = new Store();
    obj1.getsoap(20);
    obj2.getperfume(30);
    obj3.getshampoo(15);
}
}