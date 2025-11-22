public class Book extends Library {
    String Author;
    int Pages;

    //konstraktor dengan parameter
    public Book(String Title, String Publisher, int Year, String Author, int Pages){
        super(Title, Publisher, Year);
        this.Author = Author;
        this.Pages = Pages;
    }

    //method
    public void print() {
        super.print();
        System.out.println("Author: "+ Author);
        System.out.println("Pages: "+ Pages);
    }
}
