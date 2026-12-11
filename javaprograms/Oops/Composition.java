package Oops;

import java.util.ArrayList;
import java.util.List;

class Book{
    String title;
    Book(String title){
        this.title=title;
    }
}
class Library{
    List<Book> books=new ArrayList<>();
    public void addBook(Book b){
        books.add(b);
    }
    int getBookCount(){
        return books.size();
    }
}
public class Composition{
    public static void main(String[] args){
        Library l=new Library();
        Book b1=new Book("Java");
        Book b2=new Book("Python");
        Book b3=new Book("Maths");
        l.addBook(b1);
        l.addBook(b2);
        l.addBook(b3);
        System.out.println(l.getBookCount());
    }
}
