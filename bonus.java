import java.util.Scanner;

public class bonus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter sales percentage");
        double s = scanner.nextDouble();
        System.out.println("Enter attendance percentage");
        double a = scanner.nextDouble();

        if(s>=95 && a==100){
            System.out.println("60% bonus");
        } else if(s>=95 && a>=90){
            System.out.println("40% bonus");
        }
        else if(s>=80 && a==100){
            System.out.println("40% bonus");
        } else if(s>=80 && a>=90){
            System.out.println("20% bonus");
        }
        else{
            System.out.println("5% bonus");
        }
    }
}
