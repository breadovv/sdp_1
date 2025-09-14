public class Main {
    public static void main(String[] args) {
        GameBuilder gta = GameRepository.createGTA();
        GameBuilder witcher = GameRepository.createWitcher();

        System.out.println(gta);
        System.out.println(witcher);
    }
}
