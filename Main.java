class Student {

    // private variable
    private int marks;

    // setter method
    public void setMarks(int m) {
        marks = m;
    }

    // getter method
    public int getMarks() {
        return marks;
    }
}

public class Main {
    public static void main(String[] args) {

        Student s = new Student();

        s.setMarks(90);

        System.out.println(s.getMarks());
    }
}