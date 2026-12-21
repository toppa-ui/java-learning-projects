public class LibraryItem {

    private String title;
    private int year;

    public LibraryItem(String title, int year) {
        this.title = title;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYear() {
        return year;
    }

    public void displayInfo() {
        System.out.println(title + " - " + year);
    }
    public static void main(String[] args){

        LibraryItem item1=new LibraryItem("Java Programming",2026);

item1.setTitle("Object-Oriented Programming");

    }
}

