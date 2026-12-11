public class Operator {
    public static void main(String[] args) {
        int x = 5;

        System.out.println(x++ + 9 - x--); // == 8
        System.out.println(++x + 9 - --x);  // == 10
        System.out.println(5<<2); // == 20
        System.out.println(18>>2); // == 4
        System.out.println(18>>>2); // == 4
        System.out.println(18>>>2); // == 4
        
    }
}
