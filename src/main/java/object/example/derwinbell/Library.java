package object.example.derwinbell;

public class Library {
    private String title;
    private String author;
    private int pages;
    private boolean checkedOut;
    private int dueDays;

    public Library(String title, String author, int pages, boolean checkedOut, int dueDays) {
        if (pages <= 0) {
            throw new IllegalArgumentException("Pages must be greater than 0");
        }
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.checkedOut = checkedOut;
        this.dueDays = dueDays;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPages() {
        return pages;
    }

    public boolean isCheckedOut() {
        return checkedOut;
    }

    public int getDueDays() {
        return dueDays;
    }
    public void checkOut(){
        checkedOut = true;
    }

    public void returnBook(){
        checkedOut = false;
    }


}
