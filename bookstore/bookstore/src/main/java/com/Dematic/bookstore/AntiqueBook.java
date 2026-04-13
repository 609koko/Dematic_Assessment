package com.Dematic.bookstore;
//inherit the book class
public class AntiqueBook extends Book {
    
    private int releaseYear;

    public AntiqueBook() {}
     // retriver
    public int getReleaseYear() {
        return releaseYear;
    }
      // Sets the year posted via POST
    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }
    
    
}
