public class novel extends Book {
    int Harga;

    //konstraktor dengan parameter
public novel (String Title, String Publisher, int Year, String Author, int Pages, int Harga){
        super(Title, Publisher, Year, Author, Pages);
        this.Harga = Harga;
    }

    //method
    public void print() {
        super.print();
        System.out.println("Harga: "+ Harga);
    }
}