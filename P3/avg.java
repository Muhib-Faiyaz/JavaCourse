public class avg {
    public static void main(String[] args) {

        double[] arr = {10,20,30,40,50};
        double sum=0;

        for(int i=0; i<arr.length; i++){
            sum += arr[i];
        }
        double av = sum/arr.length;
        System.out.println("Average is: "+av);
    }
}
