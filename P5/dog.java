public class dog {
    String name,breed;
    int age;

    dog(String name,int age,String breed){
        this.name=name;
        this.age = age;
        this.breed=breed;
    }
    void bark(){
        System.out.println(name+" is barking");
    }
    void spin(){
        System.out.println(name+" is spinning");
    }
    void run(){
        System.out.println(name+" is running");
    }

    public static void main(String[] args) {
        dog d=new dog("Boyyy",3,"Deshi");
        System.out.println("name : "+d.name);
        System.out.println("age "+d.age);
        System.out.println("breed: "+d.breed);
        d.bark();
        d.spin();
        d.run();
    }
}
