package JavaTest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

class LimitExceedException extends Exception{
    public LimitExceedException(String message){
        super(message);
    }
}
abstract class LibraryItem {
    private int id;
    private String title;
    private boolean available = true;

    public LibraryItem(int id, String title) {
        this.id=id;
        this.title=title;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }

    public abstract int getLoanDays();

    public abstract int calculateFine(int daysLate);

    public void checkOut() {
        if (!available) {
            throw new IllegalStateException("Item Already Checked Out");
        }
        available = false;
    }

    public void checkIn() {
        if (available) {
            throw new IllegalStateException("Item Already Available");
        }
        available = true;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof LibraryItem)) return false;
        LibraryItem other = (LibraryItem) obj;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
class book extends LibraryItem{
    public book(int id,String title){
        super(id,title);
    }
    @Override
    public int getLoanDays(){
        return 14;
    }

    @Override
    public int calculateFine(int daysLate) {
        return daysLate*2;
    }
}
class magzine extends LibraryItem{
    public magzine(int id,String title){
        super(id, title);
    }

    @Override
    public int getLoanDays() {
        return 7;
    }

    @Override
    public int calculateFine(int daysLate) {
        return daysLate*1;
    }
}
class DVD extends LibraryItem{
    public DVD(int id,String title){
        super(id, title);
    }

    @Override
    public int getLoanDays() {
        return 3;
    }

    @Override
    public int calculateFine(int daysLate) {
        return daysLate*5;
    }
}
class Member{
    List<LibraryItem> l=new ArrayList<>();
    public void borrowItem(LibraryItem item) throws LimitExceedException{
        if(l.size()>=3){
            throw new LimitExceedException("Limit Exceeded");
        }else {
            item.checkOut();
            l.add(item);
        }
    }
    public double returnItem(LibraryItem item,int daysLate){
       if(!l.remove(item)){
           throw new IllegalStateException("Member does not hold this item");
       }else{
           item.checkIn();
           return item.calculateFine(daysLate);
       }
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        List<LibraryItem> items = Arrays.asList(
                new book(1, "Java Basics"),
                new magzine(2, "Tech Monthly"),
                new DVD(3, "Java Tutorial")
        );

        for (LibraryItem item : items) {
            System.out.println(item.getTitle()
                    + " | Loan days: " + item.getLoanDays()
                    + " | Fine for 5 days: " + item.calculateFine(5));
        }

        Member member = new Member();
        try {
            member.borrowItem(items.get(0));
            member.borrowItem(items.get(1));
            member.borrowItem(items.get(2));
            member.borrowItem(new book(4, "Advanced Java"));
        } catch (LimitExceedException e) {
            System.out.println("Limit error: " + e.getMessage());
        }

    }
}
