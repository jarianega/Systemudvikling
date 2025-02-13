package opg2;

public class KontoApp {
    public static void main(String[] args) {
        Konto konto = new Konto("Budgetkonto", 1234);
        System.out.println("Konto: " + konto.getKontoType() + konto.getNr());
        System.out.println("Status: " + konto.getStatus());
        System.out.println("Saldo: " + konto.getSaldo());
        konto.indsætBeløb(100);
        System.out.println("Saldo: " + konto.getSaldo());
        konto.hævBeløb(50);
        System.out.println("Saldo: " + konto.getSaldo());
        konto.lukKonto();
        System.out.println("Status: " + konto.getStatus());
        konto.indsætBeløb(100);
    }
}
