package OOP.AGGREGATION;

public class AGGREGATION {
    public static void main (String [] args){

        // AGGREGATION --> Represents a " has-a " relationship between objects.

        Book book1 = new Book("HC VERMA" , 600);
        Book book2 = new Book("RD SHARMA", 450);
        Book book3 = new Book("HISTORY OF THE VDF CLG " , 2000);

        Book[] books = {book1, book2, book3 };

        
        Library library = new Library("VDF LIBRARY", 2008 , books);

        // for (Book book: books){
        //    System.out.println(book.DisplayInfo()); 
        // }

        library.infoLibrary();
    }
    
}
