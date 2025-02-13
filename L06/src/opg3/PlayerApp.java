package opg3;

public class PlayerApp {
    public static void main(String[] args) {
        Player player = new Player("spiller", "klub", "position", 1);
        System.out.println("Name: " + player.getName());
        System.out.println("Club: " + player.getClub());
        System.out.println("Position: " + player.getPosition());
        System.out.println("Number: " + player.getNumber());
        player.transferClub("anden klub");
        System.out.println("Club: " + player.getClub());
        player.setNumber(2);
        player.setPosition("ny position");
        player.setStatus("status");
        System.out.println("Number: " + player.getNumber());
        System.out.println("Position: " + player.getPosition());
        System.out.println("Status: " + player.getStatus());
        Coach coach = new Coach("coach");
        player.addCoach(coach);
        // System.out.println("Coach: " + player.getCoach());
    }
}
