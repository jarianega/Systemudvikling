package køretøjer;

public class Test {
    public static void main(String[] args) {
        Køretøj køretøj = new Køretøj(2,5,"mærke", "farve");
        køretøj.udskrivKøretøj();
        Bil bil = new Bil(4,6,"mærke", "farve",false, "motortype", "brændstof");
        bil.udskrivBil();

    }
}
