public class Demo{
    int sum(int a, int b)
    {
        int c = a+b;
        return c;
    }
    public static void main(String[] args) {
        Demo obj = new Demo();
        int sum = obj.sum(10, 20);
        System.out.println("Sum: " + sum);
    }
}