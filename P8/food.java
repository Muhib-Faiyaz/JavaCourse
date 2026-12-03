class Restaurant {
    double calculateTotalBill(double foodPrice){
        return foodPrice+foodPrice*.10;
    }
    int estimateDeliveryTime(){ return 40; }
}
class FastFoodRestaurant extends Restaurant {
    double calculateTotalBill(double foodPrice){
        return foodPrice+foodPrice*.15;
    }
    int estimateDeliveryTime(){ return 20; }
}
class FineDiningRestaurant extends Restaurant {
    int estimateDeliveryTime(){ return 60; }
}
public class food {
    public static void main(String[] args){
        Restaurant r=new Restaurant();
        Restaurant f=new FastFoodRestaurant();
        Restaurant d=new FineDiningRestaurant();
        System.out.println("normal bill: "+r.calculateTotalBill(500));
        System.out.println("delivery "+r.estimateDeliveryTime()+" mins");
        System.out.println("fast food bill : "+f.calculateTotalBill(500));
        System.out.println("delivery "+f.estimateDeliveryTime()+" mins");
        System.out.println("fine dining bill: "+d.calculateTotalBill(500));
        System.out.println("delivery "+d.estimateDeliveryTime()+" mins");
    }
}
