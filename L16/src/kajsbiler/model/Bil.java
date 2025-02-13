package kajsbiler.model;

public class Bil {
    private final char gruppe;
    private final int pris;
    private String afdeling;
    Tilstand tilstand;
    Lejekontrakt lejekontrakt;

    public Bil(char gruppe, int pris, String afdeling){
        this.gruppe = gruppe;
        this.pris = pris;
        this.afdeling = afdeling;
        this.tilstand = Tilstand.LEDIG;
    }

    public char getGruppe() {
        return gruppe;
    }

    public int getPris() {
        return pris;
    }

    public Tilstand getTilstand() {
        return tilstand;
    }

    public Lejekontrakt getLejekontrakt() {
        return lejekontrakt;
    }

    public void skiftAfdeling(String afdeling){
        if(tilstand == Tilstand.LEDIG){
            this.afdeling = afdeling;
        }
    }

    public void sendBilTilReperation(){
        if(tilstand == Tilstand.LEDIG){
            tilstand = Tilstand.REPERATION;
        }
    }
}
