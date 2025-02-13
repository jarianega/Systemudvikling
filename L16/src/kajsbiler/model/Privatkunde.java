package kajsbiler.model;

public class Privatkunde extends Kunde{
    private int alder;
    private String kørekort;

    public Privatkunde(String navn, String adresse, String betalingsoplysninger, int alder, String kørekort) {
        super(navn, adresse, betalingsoplysninger);
        this.alder = alder;
        this.kørekort = kørekort;
    }

    public int getAlder() {
        return alder;
    }

    public String getKørekort() {
        return kørekort;
    }
}
