public class EvenWhile {
    public static void main(String[] args) {
        int sum = 0;
        int i = 2;

        while (i <= 20) {
            System.out.print(i + " ");
            sum += i;
            i += 2;
        }
        System.out.println("Sum: " + sum);
    }
}