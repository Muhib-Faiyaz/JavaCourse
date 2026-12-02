public class book {
    String title,author;

    book(String title){
        this.title=title;
    }
    book(String title, String author){
        this.title = title;
        this.author=author;
    }
    void show(){
        System.out.println("title: "+title);
        System.out.println("author : "+author);
    }

    public static void main(String[] args) {
        book b1=new book("Java basics");
        book b2 = new book("NONE","BOy");
        b1.show();
        System.out.println();
        b2.show();
    }
}
