public abstract class Book implements BookInterface {
    private final String title;
    private boolean isAvailable;

    public Book(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        this.title = title.trim();
        this.isAvailable = true;
    }

    @Override
    public boolean isAvailable() {
        return isAvailable;
    }

    @Override
    public String getTitle() {
        return title;
    }

    protected boolean canBorrow(User user) {
        return true;
    }

    @Override
    public boolean borrowBook(User user) {
        if (user == null) {
            return false;
        }
        if (!isAvailable) {
            return false;
        }
        if (!canBorrow(user)) {
            return false;
        }
        isAvailable = false;
        return true;
    }

    @Override
    public boolean returnBook() {
        if (isAvailable) {
            return false;
        }
        isAvailable = true;
        return true;
    }
}
