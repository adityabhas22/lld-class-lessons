interface IUpdate {
    void update();
}

class BackgroundUpdate implements IUpdate {
    Background background;
    public BackgroundUpdate(Background background) {
        this.background = background;
    }
    public void update() {
        background.setBackgroundImage("new background image");
        System.out.println("Background updated: " + background.getBackgroundImage());
    }
}

class MusicUpdate implements IUpdate {
    Music music;
    public MusicUpdate(Music music) {
        this.music = music;
    }
    public void update() {
        music.setMusicFile("new music file");
        System.out.println("Music updated: " + music.getMusicFile());
    }
}

class PlayerInfoUpdate implements IUpdate {
    PlayerInfo playerInfo;
    public PlayerInfoUpdate(PlayerInfo playerInfo) {
        this.playerInfo = playerInfo;
    }
    public void update() {
        playerInfo.setPlayerName("new player name");
        playerInfo.setPlayerScore(10);
        playerInfo.setPlayerHealth(200);
        System.out.println("Player info updated: " + playerInfo.getPlayerName());
        System.out.println("Player score updated: " + playerInfo.getPlayerScore());
        System.out.println("Player health updated: " + playerInfo.getPlayerHealth());
    }
}