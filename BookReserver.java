

public interface BookReserver {
    void reserveBook(String title);
}



/*LibraryUser> reservedBook;

    // Constructor
    public Bookreserver() {
        this.reservedBook = new ArrayList<>();
    }

    // Método para agregar una reserva
    public void reserverBook(LibraryUser user) {
        reservedBook.add(user);
        System.out.println("Book reserved for user: " + user.getName());
    }

    // Método para modificar la disponibilidad (eliminar reserva)
    public boolean modifyAvailability(String name) {
        Iterator<LibraryUser> iterator = reservedBook.iterator();
        while (iterator.hasNext()) {
            LibraryUser ShowUser = iterator.next();
            if (ShowUser.getName().equals(name)) {
                iterator.remove(); // Se elimina la reserva
                System.out.println("Reservation removed for user: " + name);
                return true; // Operación exitosa
            }
        }
        System.out.println("No reservation found for user: " + name);
        return false; // No se encontró el usuario
    }

    // Método para mostrar todas las reservas
    public void showReservations() {
        if (reservedBook.isEmpty()) {
            System.out.println("No reservations currently.");
        } else {
            System.out.println("Current reservations:");
            for (LibraryUser (user : reservedBook)){
                System.out.println("-" + user.getName());
            }

            }
    // Método para modificar la disponibilidad (eliminar reserva)
    public boolean modifyAvailability(String name) {
        Iterator<Libraryuser> iterator = reservedBook.iterator();
        while (iterator.hasNext()) {
            Libraryuser showUser = iterator.next();
            if (showUser.getName().equals(name)) {
                iterator.remove(); // Se elimina la reserva
                System.out.println("Reservation removed for user: " + name);
                return true; // Operación exitosa
            }
        }
        System.out.println("No reservation found for user: " + name);
        return false; // No se encontró el usuario
    }

    // Método para mostrar todas las reservas
    public void showReservations() {
        if (reservedBook.isEmpty()) {
            System.out.println("No reservations currently.");
        } else {
            System.out.println("Current reservations:");
            for (Libraryuser user : reservedBook) {
                System.out.println("- " + user.getName());
            }
        }
    }
}/* */
