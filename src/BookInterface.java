public interface BookInterface {
     String getTitle();

     boolean isAvailable();

     boolean borrowBook(User user);

     boolean returnBook();
}
