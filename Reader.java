public class Reader extends LibraryUser implements BookReserver {

    public Reader(String name) {
        super(name);
    }

    @Override
    public void reserveBook(String title) {
        System.out.println(getName() + " has reserved the book: " + title);
    }
}