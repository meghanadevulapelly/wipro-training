public class SumOfDigits {
    public static void main(String[] args) {
        int num = 12345;
        int sum = 0;

        while (num != 0) {
            sum += num % 10; // Add the last digit to sum
            num /= 10;       // Remove the last digit from num
        }

        System.out.println("Sum of digits: " + sum);
    }
}
