public class product {
    static void filterProducts(String cat){
        System.out.println("searching for "+cat);
    }

    static void filterProducts(int min,int max){
        System.out.println("price between "+min+" and "+max);
    }

    static void filterProducts(String brand, boolean byBrand){
        if(byBrand){
            System.out.println("brand : "+brand);
        }
    }

    static void filterProducts(String cat,int min,int max){
        System.out.println(cat+" with price "+min+" to "+max);
    }

    static void filterProducts(String cat,int min,int max,String brand){
        System.out.println(cat+" price range: "+min+"-"+max+" brand "+brand);
    }

    public static void main(String[] args) {
        filterProducts("electronics");
        filterProducts(100,500);
        filterProducts("Apple",true);
        filterProducts("fashion",100,500);
        filterProducts("electronics",100,500,"Apple");
    }
}
