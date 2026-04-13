package com.Dematic.bookstore;

//science journal is another type of Book
public class ScienceJournal extends Book  {
    //extra field
    private int scienceIndex;

    public ScienceJournal() {}

    public int getScienceIndex(){
        return scienceIndex;
    }

    public void setScienceIndex(int scienceIndex) {
        this.scienceIndex = scienceIndex;
    
    }
}
