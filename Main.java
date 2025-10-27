import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Crear objetos
        System.out.println("Ingrese el nombre del Reader:");
        Reader reader = new Reader(sc.nextLine());

        System.out.println("Ingrese el nombre del LibraryAssistant:");
        LibraryAssistant assistant = new LibraryAssistant(sc.nextLine());

        System.out.println("Ingrese el nombre del WebAdmin:");
        WebAdmin admin = new WebAdmin(sc.nextLine());

        // Mostrar usuarios
        System.out.println("\n=== Usuarios registrados ===");
        reader.showUser();
        assistant.showUser();
        admin.showUser();

        // Interacción
        System.out.println("\nIngrese el título del libro para reservar:");
        String bookTitle = sc.nextLine();

        System.out.println("\n--- Acciones del Reader ---");
        reader.reserveBook(bookTitle);

        System.out.println("\n--- Acciones del WebAdmin ---");
        admin.reserveBook(bookTitle);
        admin.modifyAvailability(bookTitle, true);

        System.out.println("\n--- Acciones del LibraryAssistant ---");
        assistant.modifyAvailability(bookTitle, false);

        sc.close();
    }
}

/*
 * import java.util.ArrayList;
 * import java.util.Scanner;
 * 
 * public class Libraryassistant {
 * public static void main(String[] args) {
 * Scanner sc = new Scanner(System.in);
 * 
 * // Crear objetos de cada tipo
 * Reader reader = new Reader("Ana");
 * Libraryassistant assistant = new showUser("Carlos");
 * WebAdmin admin = new WebAdmin("Lucía");
 * 
 * // Mostrar usuarios
 * reader.showUser();
 * assistant.showUser();
 * admin.showUser();
 * 
 * // Interacciones
 * System.out.println("Ingrese el título del libro para reservar:");
 * String bookTitle = sc.nextLine();
 * 
 * reader.reserveBook(bookTitle);
 * admin.reserveBook(bookTitle);
 * 
 * assistant.modifyAvailability(bookTitle, false);
 * admin.modifyAvailability(bookTitle, true);
 * 
 * sc.close();
 * }
 * }/*
 */
