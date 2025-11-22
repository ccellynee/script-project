public class DigitalMagazine extends Magazine {
    Double FileSizeMb;
    String DownloadLink;

    //getter
    public String getDownload(){
        return DownloadLink;
    }

    //setter
    public void setDownload(String DownloadLink){
        this.DownloadLink = DownloadLink;
    }
    
    
    //konstraktor dengan parameter
     public DigitalMagazine( String Month, int IssuesNumber, Double FileSizeMb, String DownloadLink, String Title, String Publisher, int Year ) {
        super(Title, Publisher, Year, IssuesNumber, Month);
        this.DownloadLink = DownloadLink;
        this.FileSizeMb = FileSizeMb;
     }

     //method
    public void print() {
        super.print();
        System.out.println("File size Mb: "+ FileSizeMb);
        System.out.println("Download link: "+ DownloadLink);
    }
}
