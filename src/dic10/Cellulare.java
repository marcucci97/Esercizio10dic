package dic10;

public class Cellulare {

	private double creditoDisponibile;
	private int chiamateEffettuate;
	private double tariffa;
	
	public boolean puoChiamare() {
		if (creditoDisponibile >0 && tariffa >0) {
			return true;
		} else {
			System.out.println("[ERRORE] Impossibile chiamare: credito esaurito o tariffa non impostata");
			return false;
		}
	}

	// 1)
	public void ricarica(int importo) {
		if (importo == 5 || importo == 10 || importo == 25) {
			creditoDisponibile += importo;
			double creditoArrotondato = Math.round(creditoDisponibile * 100.0) / 100.0;
			System.out.println("[SMS] Ricarica di " + importo + "€ effettuata. Nuovo credito: " + creditoArrotondato + "€.");
		} else {
			System.out.println("[SMS] Operazione annullata: importi consentiti solo €: 5, 10 o 25.");
		}
	}

	// 2)
	public void impostaTariffa(double centesimiAlMinuto) {
		if (centesimiAlMinuto > 0) {
			tariffa = centesimiAlMinuto;
			System.out.println("[SMS] Piano tariffario aggiornato: " + tariffa + " cent/min.");
		} else {
			System.out.println("[ERRORE] La tariffa deve essere maggiore di zero.");
		}
	}

	// 3)
	public void chiama(String numero, double minuti) {
		if (creditoDisponibile <= 0 || tariffa <= 0) {
			System.out.println("[ERRORE] Impossibile chiamare: credito esaurito o tariffa non impostata.");
			return;
		}
		if (minuti <= 0) {
			System.out.println("[ERRORE] Inserire una durata valida (almeno 1 minuto).");
			return;
		}

			double costoChiamata = (tariffa / 100.0) * minuti;
			chiamateEffettuate++;

		if (creditoDisponibile < costoChiamata) {
			creditoDisponibile = 0;
			System.out.println("[SMS] Chiamata verso " + numero + " interrotta per credito insufficiente. Credito residuo: 0.0 €.");
		} else {
			creditoDisponibile -= costoChiamata;
            
			double costoArrotondato = Math.round(costoChiamata * 100.0) / 100.0;
			double creditoArrotondato = Math.round(creditoDisponibile * 100.0) / 100.0;
            
			System.out.println("[SMS] Chiamata verso " + numero + " completata (" + minuti + " min). Costo: " + costoArrotondato + "€. Credito residuo: " + creditoArrotondato + "€.");
		}
	}

	// 4)
	public void visualizzaCredito() {
		double creditoArrotondato = Math.round(creditoDisponibile * 100.0) / 100.0;
		System.out.println("[INFO] Credito disponibile: " + creditoArrotondato + "€.");
	}

	// 5)
	public void visualizzaChiamate() {
		System.out.println("[INFO] Chiamate effettuate: " + chiamateEffettuate);
	}

	// 6)
	public void azzeraChiamate() {
		chiamateEffettuate = 0;
		System.out.println("[INFO] Registro chiamate azzerato.");
	}
}
