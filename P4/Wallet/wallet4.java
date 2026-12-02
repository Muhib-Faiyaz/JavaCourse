public class wallet4 {
    static class Wallet {
        private double balance;
        private final int id;
        private static int count=0;
        private String lastMode="none";
        Wallet(){ this(0); }
        Wallet(double balance){
            this.balance=balance;
            id=++count;
        }
        void deposit(double amount){
            balance+=amount;
        }
        void withdraw(double amount){
            withdraw(amount,"NORMAL");
        }
        void withdraw(double amount,String mode){
            if(amount>0 && amount<=balance){
                balance-=amount;
                lastMode=mode;
            }
        }
        String getLastMode(){
            return lastMode;
        }
        double getBalance(){ return balance; }
    }
    public static void main(String[] args) {
        Wallet w=new Wallet(500);
        w.withdraw(50);
        System.out.println("last mode: "+w.getLastMode());
        w.withdraw(100,"ATM");
        System.out.println("last mode : "+w.getLastMode());
        System.out.println("balance "+w.getBalance());
    }
}
