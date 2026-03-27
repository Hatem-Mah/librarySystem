public class User {
    private String name;
    private boolean isPremium;

    public User(String name) {
        this(name, false);
    }

    public User(String name, boolean isPremium) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("User name cannot be empty");
        }
        this.isPremium = isPremium;
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    public boolean isPremium() {
        return isPremium;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        }
    }

    public void setPremium(boolean premium) {
        isPremium = premium;
    }

}
