public class ReverseAlgorithm {
    public static void main(String[] args) {

        String text = "Jerry";
        String reversed = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            reversed = reversed + text.charAt(i);
        }

        System.out.println(reversed);
    }
}