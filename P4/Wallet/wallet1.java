public class wallet1 {
    static double deposit(double balance,double amount){
        return balance+amount;
    }
    static double withdraw(double balance,double amount){
        if(amount>balance) return balance;
        return balance-amount;
    }
    public static void main(String[] args) {
        double balance_1=100, balance_2=200;
        balance_1=deposit(balance_1,50);
        balance_2=withdraw(balance_2,30);
        System.out.println("wallet 1 : "+balance_1);
        System.out.println("wallet 2: "+balance_2);
    }
}
