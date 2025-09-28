package OOP.AGGREGATION;

public class Library {

    String Name ; 
    int Published_yr ;
    Book[] books  ;

    Library(String Name , int Published_yr, Book[] books) {      // AGAR MAINE YE LIBRARY KO HATA DIYA MATLB AGAR LIBRARY NHI BHI HOTI TOH BOOKS TOH HAI HI 
                                                                 // BOOKS INDEPENDENT HAI 
        this.Name = Name ;
        this.Published_yr = Published_yr ;
        this.books = books ; 
    }

    void infoLibrary(){
        System.out.println(this.Name + " (" + this.Published_yr + ") ");
        System.out.println(" ");
        System.out.println("Books : ");

        for (Book book: books ){
           System.out.println(book.DisplayInfo());
        }
        
    }
    
    
}
