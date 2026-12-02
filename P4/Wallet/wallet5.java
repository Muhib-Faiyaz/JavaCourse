public class wallet5 {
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
        void deposit(double amount){ balance+=amount; }
        void withdraw(double amount){
            withdraw(amount,"NORMAL");
        }
        void withdraw(double amount,String mode){
            if(amount>0 && amount<=balance){
                balance-=amount;
                lastMode=mode;
            }
        }
        String getLastMode(){ return lastMode; }
        void show(){
            System.out.println("id "+id+" balance: "+balance);
        }
    }
    static void addBonus(Wallet w,double amount){
        w.deposit(amount);
    }
    static void swap(Wallet a,Wallet b){
        Wallet temp=a;
        a=b;
        b=temp;
    }
    public static void main(String[] args) {
        Wallet w1=new Wallet(100);
        Wallet w2=new Wallet(200);
        addBonus(w1,50);
        System.out.println("before swap");
        w1.show();
        w2.show();
        swap(w1,w2);
        System.out.println("after swap");
        w1.show();
        w2.show();
    }
}
