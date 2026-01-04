package W7_Exception_Handling;
import java.util.*;

class YearOutOfRangeException extends Exception{
    YearOutOfRangeException(String m){
        super(m);
    }
}

class Book{
    private String title;
    private int publicationYear;

    public Book(String title, int publicationYear) {
        this.title = title;
        this.publicationYear = publicationYear;
    }

    public String checkAndGetTitle() throws YearOutOfRangeException{
        if (publicationYear <=2022 || publicationYear > 2000) {
            return title;
        } 
        else{
            throw new YearOutOfRangeException("Publication year "+publicationYear+" is out of range for book: "+title);
        }     
    }
}
public class Exception3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Book> library=new ArrayList<>();
        for (int i=0;i<3;i++){
            Book b=new Book(sc.nextLine(),sc.nextInt());
            library.add(b);
        }
        for (Book b:library){
            try{
                System.out.println(b.checkAndGetTitle());
            }
            catch(YearOutOfRangeException e){
                System.out.println(e.getMessage());
            }
        }
        sc.close();

    }
    
}
