public class LibraryAssistant extends LibraryUser implements AvailabilityManager {

    public LibraryAssistant(String name) {
        super(name);
    }

    @Override
    public void modifyAvailability(String title, boolean available) {
        System.out.println("Assistant " + getName() + " changed availability of '" + title
                + "' to: " + (available ? "Available" : "Not available"));
    }
}
