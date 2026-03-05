class Client {
    public static void main(String[] args) {
        Background background = new Background("first background");
        Music music = new Music("first music");
        PlayerInfo playerInfo = new PlayerInfo("John", 100, 100);
        EventPublisher eventPublisher = new EventPublisher();
        background.getBackgroundImage();
        music.getMusicFile();
        System.out.println("Player info: " + playerInfo.getPlayerName());
        System.out.println("Player score: " + playerInfo.getPlayerScore());
        System.out.println("Player health: " + playerInfo.getPlayerHealth());

        eventPublisher.subscribe(new BackgroundUpdate(background));
        eventPublisher.subscribe(new MusicUpdate(music));
        eventPublisher.subscribe(new PlayerInfoUpdate(playerInfo));

        eventPublisher.update();
        background.getBackgroundImage();
        music.getMusicFile();
        playerInfo.getPlayerName();
        playerInfo.getPlayerScore();
        playerInfo.getPlayerHealth();
    }
}