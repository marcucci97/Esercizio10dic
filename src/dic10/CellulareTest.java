package dic10;
import java.util.Scanner;

public class CellulareTest {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Cellulare telefono = new Cellulare();
		int scelta;

		do {
			System.out.println("______ MENU ______");
			System.out.println("1. Ricarica");
			System.out.println("2. Imposta tariffa");
			System.out.println("3. Chiama");
			System.out.println("4. Credito");
			System.out.println("5. Contatore chiamate");
			System.out.println("6. Azzera chiamate");
			System.out.println("7. Spegni");
			System.out.print("Seleziona un'opzione: ");

			scelta = scanner.nextInt();

			switch (scelta) {
			case 1:
				System.out.print("Inserisci solo l'importo della ricarica (5, 10 o 25): €");
				int importo = scanner.nextInt();
				telefono.ricarica(importo);
			break;

			case 2:
				System.out.print("Inserisci la nuova tariffa in centesimi/minuto (es. 15): ");
				double nuovaTariffa = scanner.nextDouble();
				telefono.impostaTariffa(nuovaTariffa);
			break;

			case 3:
				if (telefono.puoChiamare()) {
					System.out.print("Digita il numero da comporre: ");
					String numero = scanner.next();
					System.out.print("Digita i minuti di durata (inserisci la virgola tra min. e sec.): ");
					double minuti = scanner.nextDouble();
					telefono.chiama(numero, minuti);
				}
			break;

			case 4:
				telefono.visualizzaCredito();
			break;

			case 5:
				telefono.visualizzaChiamate();
			break;

			case 6:
				telefono.azzeraChiamate();
			break;

			case 7:
				System.out.println("Spegnimento del cellulare in corso...");
			break;

			default:
				System.out.println("Scelta non valida. Riprova.");
			}
			
		} while (scelta != 7);

		scanner.close();
		System.exit(0);
	}
}
