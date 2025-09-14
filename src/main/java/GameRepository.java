public class GameRepository {
    public static GameBuilder createGTA() {
        return new GameBuilder.Builder()
                .title("GTA VI")
                .genre("Action")
                .price(99.99)
                .build();
    }

    public static GameBuilder createWitcher() {
        return new GameBuilder.Builder()
                .title("The Witcher 3")
                .genre("RPG")
                .price(0.01)
                .build();
    }
}
