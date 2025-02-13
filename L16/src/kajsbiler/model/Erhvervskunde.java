package kajsbiler.model;

public class Erhvervskunde extends Kunde{
    private String firma;
    private String kontaktperson;
    private int abonnementsnr;

    public Erhvervskunde(String navn, String adresse, String betalingsoplysninger, String firma, String kontaktperson, int abonnementsnr) {
        super(navn, adresse, betalingsoplysninger);
        this.firma = firma;
        this.kontaktperson = kontaktperson;
        this.abonnementsnr = abonnementsnr;
    }

    public String getFirma() {
        return firma;
    }

    public String getKontaktperson() {
        return kontaktperson;
    }

    public int getAbonnementsnr() {
        return abonnementsnr;
    }
}
