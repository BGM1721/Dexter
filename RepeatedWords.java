public class RepeatedWords {
    public static void main(String[] args) {

        String text = "java is easy java is powerful java";

        String[] words = text.split(" ");

        for (int i = 0; i < words.length; i++) {

            int count = 1;

            for (int j = i + 1; j < words.length; j++) {

                if (words[i].equals(words[j])) {
                    count++;
                    words[j] = "0"; // mark as counted
                }
            }

            if (!words[i].equals("0")) {
                System.out.println(words[i] + " = " + count);
            }
        8u
    }
}