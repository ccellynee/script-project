public class Library {
    String Title;
    String Publisher;
    int Year;

    //konstraktor dengan parameter
    public Library(String Title, String Publisher, int Year) {
        this.Title = Title;
        this.Publisher = Publisher;
        this.Year = Year;

    }

    //method
    public void print() {
        System.out.println("Title: "+ Title);
        System.out.println("Publisher: "+ Publisher);
        System.out.println("Year: "+ Year);
    }
}