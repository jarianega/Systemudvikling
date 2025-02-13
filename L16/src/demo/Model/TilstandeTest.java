package demo.Model;

import demo.Controller.Controller;

public class TilstandeTest {

	public static void main(String[] args) {

		KontoType kontotype = Controller
				.createKontoType(
						"Ungdomskonto",
						"En kontotype til unge under 25, som for at beskytte du unge ikke tillader at der hæves på en konto med saldo under 0");

		Konto k1 = Controller.createKonto(kontotype);

		Controller.foretagTransaktion(k1, 100);
		Controller.foretagTransaktion(k1, 200);
		Controller.foretagTransaktion(k1, -400);

		Controller.foretagTransaktion(k1, -200); // giver exception
		System.out.println(k1);

		Controller.lukKonto(k1);
		Controller.foretagTransaktion(k1, -100);
		System.out.println(k1);

		// Service.foretagTransaktion(k1, 200);
		// Service.foretagTransaktion(k1, -300);
		//
		// System.out.println(k1);
		//
		// Konto k2 = Service.createKonto(kontotype);
		//
		// Service.foretagTransaktion(k2, 500);
		// Service.foretagTransaktion(k2, 600);
		// Service.foretagTransaktion(k2, -1000);
		// System.out.println(k2);

	}
}
