package kos.kayzen_montuto_springboot.service;

import kos.kayzen_montuto_springboot.domain.Player;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;

@Service
public class PlayerService {
    private List<Player> players = new ArrayList<>();

    public PlayerService() {
        players.add(new Player("Lebron James", 23, "Forward"));
        players.add(new Player("Anthony Davis", 3, "Center"));
        players.add(new Player("D'Angelo Russell", 1, "Guard"));
    }

    public List<Player> getLakersPlayers() {
        return new ArrayList<>(players);
    }

    public Player getPlayerByNumber(int number) {
        return players.stream()
                .filter(player -> player.getNumber() == number)
                .findFirst()
                .orElse(null);
    }

    public void addPlayer(Player player) {
        players.add(player);
    }

    public List<Player> getPlayersByPosition(String position) {
        return players.stream()
                .filter(player -> player.getPosition().equalsIgnoreCase(position))
                .toList();
    }
}
