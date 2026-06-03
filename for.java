class Demo {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i = i + 1) {
            if (i % 2 == 0) {
                //System.out.println("Even numbers: " + i); 
            } // This closing brace must be on its own line, NOT commented out!
            else {
                System.out.println("Odd numbers: " + i);
            }
        }
    }
}