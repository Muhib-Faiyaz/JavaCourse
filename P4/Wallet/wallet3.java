public class wallet3 {
    static class Wallet {
        private double balance;
        private final int id;
        private static int count=0;

        Wallet(){
            this(0);
        }
        Wallet(double balance){
            this.balance=balance;
            id=++count;
        }
        void deposit(double amount){
            balance+=amount;
        }
        void withdraw(double amount){
            if(amount<=balance) balance-=amount;
        }
        void show(){
            System.out.println("id "+id+" balance: "+balance);
        }
    }
    public static void main(String[] args) {
        Wallet w1=new Wallet();
        Wallet w2 = new Wallet(200);
        w1.show();
        w2.show();
    }
}
