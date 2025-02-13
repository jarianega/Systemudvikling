package kajsbiler.model;

import java.time.LocalDate;

public class Lejekontrakt {
    private Bil bil;
    private Kunde kunde;
    private LocalDate startdato;
    private LocalDate slutdato;

    public Lejekontrakt(Bil bil, Kunde kunde, LocalDate startdato, LocalDate slutdato){
        this.bil = bil;
        this.bil.lejekontrakt = this;
        this.startdato = startdato;
        this.slutdato = slutdato;
        if(startdato.equals(LocalDate.now())){
            this.bil.tilstand = Tilstand.UDLEJET;
        } else{
            this.bil.tilstand = Tilstand.RESERVERET;
        }
        this.kunde = kunde;
        this.kunde.lejekontrakt = this;
    }

    public Bil getBil() {
        return bil;
    }

    public Kunde getKunde() {
        return kunde;
    }

    public LocalDate getStartdato() {
        return startdato;
    }

    public LocalDate getSlutdato() {
        return slutdato;
    }
}
