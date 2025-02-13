package demo.Controller;

import demo.Model.Konto;
import demo.Model.KontoType;
import demo.Storage.Storage;

public class Controller {

	public static KontoType createKontoType(String navn, String beskrivelse) {

		KontoType kontoType = new KontoType(navn, beskrivelse);
		Storage.addKontoType(kontoType);
		return kontoType;
	}

	public static Konto createKonto(KontoType kontoType) {
		Konto konto = null;

		konto = new Konto(kontoType);

		return konto;
	}

	public static void foretagTransaktion(Konto konto, int beløb) {
		try {
			konto.createTransaktion(beløb);
		} catch (RuntimeException exception) {
			System.out.println(exception.getMessage());
		}
	}

	public static void lukKonto(Konto konto){
		konto.lukKonto();
	}
}
