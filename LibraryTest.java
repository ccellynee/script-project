public class LibraryTest {
    public static void main(String[] args) {
    System.out.println("=== Library item ===");
    Library perpus = new Library("MY Kisah", "Andre", 20);
        perpus.print();

        System.out.println("\n=== Book ===");
        Book buku = new Book("Lavender", "Buku kita", 2022, "Lya", 300);
        buku.print();

        System.out.println("\n=== Magazine ===");
        DigitalMagazine dima = new  DigitalMagazine("Agustus", 1, 25.3, "https;//august.com", "info malang", "kompas.com", 2024);
        dima.print();

        


    }
}
