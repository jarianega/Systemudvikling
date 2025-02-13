package køretøjer;

public class Bil extends Køretøj{
    private boolean automatGear;
    private String motorType;
    private String brændstof;

    public Bil(int hjul, int gear, String mærke, String farve, boolean automatGear, String motorType, String brændstof) {
        super(hjul, gear, mærke, farve);
        this.automatGear = automatGear;
        this.motorType = motorType;
        this.brændstof = brændstof;
    }

    public void udskrivBil(){
        super.udskrivKøretøj();
        System.out.println("Automatgear? " + automatGear);
        System.out.println("Motor: " + motorType);
        System.out.println("Brændstoftype: " + brændstof);
    }
}
