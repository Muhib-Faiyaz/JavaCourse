import java.util.Scanner;

public class charCount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter a string");
        String s=scanner.nextLine();
        System.out.println("enter character :");
        char ch=scanner.nextLine().charAt(0);
        int count=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==ch) count++;
        }
        System.out.println(ch+" found "+count+" times");
    }
}
