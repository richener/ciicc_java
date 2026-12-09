package ciicc_java.Task;

public class Task3 {
    public static void main(String[] args) {
        // Change the variable of the first section, so that each if statement resolves as true
        String a = "Wow";
        String b = a;
        String c = "Hello";
        String d = "Wow!";

        boolean b1 = a == b;
        boolean b2 = d.equals(b + "!");
        boolean b3 = !c.equals(b);
        // System.out.println("a: " + a );
        // System.out.println("b: " + b );
        // System.out.println("c: " + c );
        // System.out.println("d: " + d );
        // System.out.println("b1: " + b1 + ", b2: " + b2 + ", b3: " + b3);
        if (b1 && b2 && b3) {
            System.out.println("Success");
        }
    }
}
