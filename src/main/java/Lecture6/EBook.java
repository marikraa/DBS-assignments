package Lecture6;

import jakarta.persistence.*;

@Entity
public class EBook extends Book {
    private String downloadLink;

    public EBook() {}
    public EBook(String name) {
        super(name);
    }

    public String getDownloadLink() { return downloadLink; }
    public void setDownloadLink(String downloadLink) { this.downloadLink = downloadLink; }
}