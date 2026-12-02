import java.util.Scanner;

public class palin {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter string: ");
        String s=scanner.nextLine();
        String rev="";
        for(int i=s.length()-1; i>=0;i--){
            rev+=s.charAt(i);
        }
        if(s.equals(rev))
            System.out.println("its a palindrome");
        else
            System.out.println("not palindrome");
    }
}
