public class wallet2 {
    static class Wallet {
        private double balance;
        Wallet(double balance){
            this.balance=balance;
        }
        void deposit(double amount){
            this.balance+=amount;
        }
        void withdraw(double amount){
            if(amount<=balance) this.balance-=amount;
        }
        double getBalance(){
            return balance;
        }
    }
    public static void main(String[] args) {
        Wallet w=new Wallet(100);
        w.deposit(50);
        w.withdraw(20);
        System.out.println("balance now: "+w.getBalance());
    }
}
