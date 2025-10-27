public class WebAdmin extends LibraryUser implements BookReserver, AvailabilityManager {

    public WebAdmin(String name) {
        super(name);
    }

    @Override
    public void reserveBook(String title) {
        System.out.println("Web Admin " + getName() + " reserved the book: " + title);
    }

    @Override
    public void modifyAvailability(String title, boolean available) {
        System.out.println("Web Admin " + getName() + " changed availability of '" + title
                + "' to: " + (available ? "Available (by Web Admin)" : "Not available (by Web Admin)"));
    }
}