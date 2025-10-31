package kos.kayzen_montuto_springboot.domain;
import lombok.Data;


@Data
public class Player {
    private String name;
    private int number;
    private String position;

    public Player(String name, int number, String position){
        this.name = name;
        this.number = number;
        this.position = position;
    }
}
