public class OddLoop {
    public static void main(String[] args) {
        int sum = 0;
        for (int i = 1; i <= 19; i += 2) {
            System.out.print(i + " ");
             sum += i;
        }

        System.out.println("Sum: " + sum);

        int i = 1;

        sum = 0;

        while (i <= 19) {
            System.out.print(i + " ");
            sum += i;
            i += 2;
        }

        System.out.println("Sum: " + sum);

         i = 1;
        sum = 0;
        do {
            System.out.print(i + " ");
            sum += i;
            i += 2;
        } while (i <= 19);
        System.out.println("Sum: " + sum);
    }
}
