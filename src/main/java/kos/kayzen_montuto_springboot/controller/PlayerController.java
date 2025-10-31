package kos.kayzen_montuto_springboot.controller;

import kos.kayzen_montuto_springboot.domain.Player;
import kos.kayzen_montuto_springboot.service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/players")
public class PlayerController {

    @Autowired
    private PlayerService playerService;

    @GetMapping("/lakers")
    public List<Player> getLakers() {
        return playerService.getLakersPlayers();
    }

    @GetMapping("/number/{number}")
    public ResponseEntity<Player> getPlayerByNumber(@PathVariable int number) {
        Player player = playerService.getPlayerByNumber(number);
        if (player != null) {
            return ResponseEntity.ok(player);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Void> addPlayer(@RequestBody Player player) {
        playerService.addPlayer(player);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/position/{position}")
    public List<Player> getPlayersByPosition(@PathVariable String position) {
        return playerService.getPlayersByPosition(position);
    }
}
