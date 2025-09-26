package Lecture6;

import jakarta.persistence.*;

@Entity
public class PrintedBook extends Book {
    private int pageCount;

    public PrintedBook() {}
    public PrintedBook(String name, int pageCount) {
        super(name);
        this.pageCount = pageCount;
    }

    public int getPageCount() { return pageCount; }
    public void setPageCount(int pageCount) { this.pageCount = pageCount; }
}