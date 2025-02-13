package opg3;

import java.util.ArrayList;

public class Player {
    private String name;
    private String club;
    private String position;
    private int number;
    private String status;
    private ArrayList<Coach> coach;

    public Player(String name, String club, String position, int number){
        this.name = name;
        this.club = club;
        this.position = position;
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void transferClub(String club) {
        this.club = club;
    }

    public String getClub() {
        return club;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getPosition() {
        return position;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public ArrayList<Coach> getCoach() {
        return coach;
    }

    public void addCoach(Coach coach){
        this.coach.add(coach);
    }
}
