package kajsbiler.model;

public abstract class Kunde {
    private String navn;
    private String adresse;
    private String betalingsoplysninger;
    Lejekontrakt lejekontrakt;

    protected Kunde(String navn, String adresse, String betalingsoplysninger){
        this.navn = navn;
        this.adresse = adresse;
        this.betalingsoplysninger = betalingsoplysninger;
    }

    public String getNavn() {
        return navn;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getBetalingsoplysninger() {
        return betalingsoplysninger;
    }

    public Lejekontrakt getLejekontrakt() {
        return lejekontrakt;
    }
}
