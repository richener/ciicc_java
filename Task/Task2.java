package ciicc_java.Task;

public class Task2 {
    public static void main(String[] args) {
        // Create all the primitives types except (double and long) with different values. Concatenate them into a string and print it to the screen so it will print: H3310 w0rld 2.0 true
        byte zero = 0;
        char h = 'H';
        short three = 3;
        int i = 10;
        float twoPointZero = 2.0f;
        boolean truth = true;

        String output = "" + h + three + three + i + " w" + zero + "rld " + twoPointZero + " " + truth;
        System.out.println(output);
    }
}
