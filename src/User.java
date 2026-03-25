public class User implements Observer {
    private String name;
    private boolean isPremium;

    public User(String name) {
        this.name = name;
    }

    public User(String name, boolean isPremium) {
        this.isPremium = isPremium;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean isPremium() {
        return isPremium;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPremium(boolean premium) {
        this.isPremium = premium;
    }

    @Override
    public void update(String message) {
        System.out.println("Notification for " + name + ": " + message);
    }
}
