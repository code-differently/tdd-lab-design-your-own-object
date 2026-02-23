package object.jordaneldridge;
import java.util.ArrayList;
import java.util.List;



public class BasketballPlayerStats {

    private int playerId;
    private String firstName;
    private String lastName;
    private String team;
    private int points;
    private int rebounds;
    private int assists;



    public BasketballPlayerStats(int playerId,
                                 String firstName,
                                 String lastName,
                                 String team,
                                 int points,
                                 int rebounds,
                                 int assists) {

        if (points < 0 || rebounds < 0 || assists < 0) {
            throw new IllegalArgumentException("Points, rebounds, and assists cannot be negative.");
        }

        this.playerId = playerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.team = team;
        this.points = points;
        this.rebounds = rebounds;
        this.assists = assists;
    }

    private List<GameStat> games = new ArrayList<>();


    // Getters
    public int getPlayerId() {
        return playerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getTeam() {
        return team;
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

    // Setters
    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public void setPoints(int points) {
        if (points < 0) {
            throw new IllegalArgumentException("Points cannot be negative.");
        }
        this.points = points;
    }

    public void setRebounds(int rebounds) {
        if (rebounds < 0) {
            throw new IllegalArgumentException("Rebounds cannot be negative.");
        }
        this.rebounds = rebounds;
    }

    public void setAssists(int assists) {
        if (assists < 0) {
            throw new IllegalArgumentException("Assists cannot be negative.");
        }
        this.assists = assists;
    }

    public void recordGame(int pts, int reb, int ast) {

        if (pts < 0 || reb < 0 || ast < 0) {
            throw new IllegalArgumentException("Game stats cannot be negative.");
        }

        GameStat game = new GameStat(pts, reb, ast);
        games.add(game);

        this.points += pts;
        this.rebounds += reb;
        this.assists += ast;
    }

    public double calculatePointsPerGame() {

        if (games.isEmpty()) {
            throw new IllegalStateException("No games recorded.");
        }

        return (double) points / games.size();
    }

    public String getGameBreakdown() {

        if (games.isEmpty()) {
            return "No games recorded.";
        }

        StringBuilder breakdown = new StringBuilder();

        for (int i = 0; i < games.size(); i++) {
            GameStat game = games.get(i);

            breakdown.append("Game ")
                    .append(i + 1)
                    .append(": ")
                    .append(game.getPoints())
                    .append(" PTS, ")
                    .append(game.getRebounds())
                    .append(" REB, ")
                    .append(game.getAssists())
                    .append(" AST\n");
        }

        return breakdown.toString();
    }




    public String getSummary() {
        return String.format("%s %s (%s): %d PTS, %d REB, %d AST",
                firstName, lastName, team, points, rebounds, assists);
    }
}
