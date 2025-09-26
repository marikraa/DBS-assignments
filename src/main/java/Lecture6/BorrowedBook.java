package Lecture6;

import jakarta.persistence.*;

import java.util.Date;

@Entity
public class BorrowedBook {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.DATE)
    private Date borrowDate;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    public BorrowedBook() {}
    public BorrowedBook(Book book, Student student, Date borrowDate) {
        this.book = book;
        this.student = student;
        this.borrowDate = borrowDate;
    }

    public Long getId() { return id; }
    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }
    public Date getBorrowDate() { return borrowDate; }
    public void setBorrowDate(Date borrowDate) { this.borrowDate = borrowDate; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
}