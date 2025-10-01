import java.util.ArrayList;
import java.util.List;

public class Player {

    public String nickname;
    public String team;
    public int age;
    public String currentTeam;

    public Player(String nickname, String team, int age, String currentTeam) {
        this.nickname = nickname;
        this.team = team;
        this.age = age;
        this.currentTeam = currentTeam;
    }

    public List<> getInfoPlayer () {
        List<Player> players = new ArrayList<Player>();
        players.add(new Player(nickname, team, age, currentTeam));
        return players;
    }
}
