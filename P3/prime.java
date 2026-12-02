import java.util.Scanner;

public class prime {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int n=scanner.nextInt();
        boolean p = true;

        if(n<=1){
            p=false;
        }
        else{
            for(int i=2; i<n; i++){
                if(n%i==0){
                    p = false;
                    break;
                }
            }
        }

        if(p==true)
            System.out.println("Prime number");
        else
            System.out.println("Not a prime number");

    }
}
