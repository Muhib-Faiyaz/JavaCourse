import java.util.Scanner;

public class medal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter grade: ");
        double g = scanner.nextDouble();
        System.out.println("Completed semester? y/n");
        char ch=scanner.next().charAt(0);

        if(g>=3.5){
            if(ch == 'y'){
                System.out.println("You got a medal");
            }
            else{
                System.out.println("No medal");
            }
        }
        else{
            System.out.println("No medal");
        }

    }
}
