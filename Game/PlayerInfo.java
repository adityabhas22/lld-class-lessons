class PlayerInfo {
    String playerName; 
    int playerScore; 
    int playerHealth; 

    public PlayerInfo(String playerName, int playerScore, int playerHealth) {
        this.playerName = playerName;
        this.playerScore = playerScore;
        this.playerHealth = playerHealth;
    }
    public String getPlayerName() {
        return playerName;
    }
    public int getPlayerScore() {
        return playerScore;
    }
    public int getPlayerHealth() {
        return playerHealth;
    }
    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }
    public void setPlayerScore(int playerScore) {
        this.playerScore = playerScore;
    }
    public void setPlayerHealth(int playerHealth) {
        this.playerHealth = playerHealth;
    }
}