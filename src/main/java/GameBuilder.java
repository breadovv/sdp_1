public class GameBuilder {
    private final String title;
    private final String genre;
    private final double price;

    private GameBuilder(Builder builder) {
        this.title = builder.title;
        this.genre = builder.genre;
        this.price = builder.price;
    }

    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return String.format("Game: %s (%s) | Price: %.2f", title, genre, price);
    }

    public static class Builder {
        private String title;
        private String genre;
        private double price;

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder genre(String genre) {
            this.genre = genre;
            return this;
        }

        public Builder price(double price) {
            this.price = price;
            return this;
        }

        public GameBuilder build() {
            return new GameBuilder(this);
        }
    }
}
