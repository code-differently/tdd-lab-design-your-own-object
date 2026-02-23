package object.jordaneldridge;

public class GameStat {

    private int points;
    private int rebounds;
    private int assists;

    public GameStat(int points, int rebounds, int assists) {
        if (points < 0 || rebounds < 0 || assists < 0) {
            throw new IllegalArgumentException("Stats cannot be negative.");
        }

        this.points = points;
        this.rebounds = rebounds;
        this.assists = assists;
    }

    public int getPoints() {
        return points;
    }

    public int getRebounds() {
        return rebounds;
    }

    public int getAssists() {
        return assists;
    }
}
