public class HistoricalBook extends Book {
    public HistoricalBook(String title) {
        super(title);
    }

    @Override
    protected boolean canBorrow(User user) {
        return user.isPremium();
    }
}
