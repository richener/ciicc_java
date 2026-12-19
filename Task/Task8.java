import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of parameters: ");
        if (!input.hasNextInt()) {
            System.out.println("Invalid number of parameters. Please try again.");
            input.close();
            return;
        }
        int inputNumber = input.nextInt();
        int[] numbers = new int[inputNumber];
        for (int i = 0; i < inputNumber; i++) {
            System.out.print("Enter parameter " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }
        int totalSum = sumAndCumulative(numbers);
        System.out.println("Total sum: " + totalSum);
        input.close();
    }

    public static int sumAndCumulative(int[] numbers) {
        int total = 0;
        for (int num : numbers) {
            int cumulative = 0;
            for (int i = 1; i <= num; i++) {
                cumulative += i;
            }
            System.out.println("Cumulative sum for " + num + ": " + cumulative);
            total += cumulative;
        }
        return total;
    }
}
