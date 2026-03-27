public class Main {
    public static void main(String[] args) {
        LibraryService alexLibrary = LibraryService.getInstance();
        System.out.println(alexLibrary.addBook(new PhysicalBook("Harry Potter")));
        System.out.println(alexLibrary.addBook(new EBook("Lord of the Rings")));
        System.out.println(alexLibrary.addBook(new HistoricalBook("Ancient Civilizations")));
        System.out.println(alexLibrary.addBook(new EBook("Harry Potter")));

        User john = new User("John", false);
        User sarah = new User("Sarah", true);

        System.out.println("\nBooks status:");
        System.out.println(alexLibrary.listBooks());

        System.out.println(alexLibrary.borrowBook("Harry Potter", john));
        System.out.println(alexLibrary.borrowBook("Harry Potter", sarah));
        System.out.println(alexLibrary.returnBook("Harry Potter"));

        System.out.println(alexLibrary.borrowBook("Ancient Civilizations", john));
        System.out.println(alexLibrary.borrowBook("Ancient Civilizations", sarah));

        System.out.println(alexLibrary.borrowBook("Lord of the Rings", john));
        System.out.println(alexLibrary.removeBook("Lord of the Rings"));
        System.out.println(alexLibrary.returnBook("Lord of the Rings"));
        System.out.println(alexLibrary.removeBook("Lord of the Rings"));

        System.out.println("\nFinal books status:");
        System.out.println(alexLibrary.listBooks());

    }
}
