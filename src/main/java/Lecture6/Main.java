package Lecture6;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        LibraryDAO dao = new LibraryDAO();

        // Create students
        Student s1 = new Student("John Doe");
        Student s2 = new Student("Maria Aalto");

        // Create books
        Book b1 = new Book("Java Fundamentals");
        Book b2 = new Book("Hibernate Basics");
        Book b3 = new Book("JPA Annotations");

        // Save students and books
        dao.save(s1);
        dao.save(s2);
        dao.save(b1);
        dao.save(b2);
        dao.save(b3);

        // Borrow books
        BorrowedBook bb1 = new BorrowedBook(b1, s1, new Date());
        BorrowedBook bb2 = new BorrowedBook(b2, s1, new Date());
        BorrowedBook bb3 = new BorrowedBook(b2, s2, new Date());
        BorrowedBook bb4 = new BorrowedBook(b3, s2, new Date());

        dao.save(bb1);
        dao.save(bb2);
        dao.save(bb3);
        dao.save(bb4);

        // Find example
        Student foundStudent = dao.find(Student.class, s1.getId());
        System.out.println("Found student: " + foundStudent.getName());

        // Update example
        foundStudent.setName("John Updated");
        dao.update(foundStudent);
        System.out.println("Updated student: " + dao.find(Student.class, s1.getId()).getName());

        // Delete example
        dao.delete(b3);
        System.out.println("Deleted book: " + b3.getTitle());

        dao.close();
    }
}