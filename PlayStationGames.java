public class PlayStationGames {
    public static void main(String[] args) {
        String[] games = {
            "God of War Ragnarok",
            "Spider-Man: Miles Morales",
            "Horizon Forbidden West",
            "The Last of Us Part II",
            "Uncharted 4: A Thief's End",
            "Ghost of Tsushima",
            "Gran Turismo 7",
            "Ratchet & Clank: Rift Apart",
            "Returnal",
            "Demon's Souls"
        };

        System.out.println("Total number of PlayStation games: " + games.length);

        for (String game : games) {
            System.out.println(game);
        }
    }
}
