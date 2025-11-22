public class Magazine extends Library {
    String Month;
    int IssuesNumber;

    //knstraktor dengan parameter
    public Magazine(String Title, String Publisher, int Year, int IssuesNumber, String Month){
        super(Title, Publisher, Year);
        this.Month = Month;
        this.IssuesNumber = IssuesNumber;
    }

    //method
    public void print() {
        super.print();
        System.out.println("Issuenumber: "+ IssuesNumber);
        System.out.println("Month: "+ Month);
    }
}
