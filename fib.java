public class fib {
    public static void main(String[] args) {

        int a=0,b=1;
        int c;

        for(int i=0;i<12;i++){
            System.out.print(a+" ");
            c = a+b;
            a=b;
            b=c;
        }

    }
}
