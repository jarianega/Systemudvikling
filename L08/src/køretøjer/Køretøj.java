package køretøjer;

public class Køretøj {
    private int hjul;
    private int gear;
    private String mærke;
    private String farve;

    public Køretøj(int hjul, int gear, String mærke, String farve){
        this.hjul = hjul;
        this.gear = gear;
        this.mærke = mærke;
        this.farve = farve;
    }

    public void udskrivKøretøj(){
        System.out.println("Antal hjul: " + hjul);
        System.out.println("Antal gear: " + gear);
        System.out.println("Mærke: " + mærke);
        System.out.println("Farve: " + farve);
    }
}
