package java_dic02_esercizi;

public class Data {

	int giorno;
	
	public void mostraGiorno() {
		
		switch(giorno) {
		
		case 1:
			System.out.println("Lunedì");
			break;
			
		case 2:
			System.out.println("Martedì");
			break;
			
		case 3:
			System.out.println("Mercoledì");
			break;
			
		case 4:
			System.out.println("Giovedì");
			break;
			
		case 5:
			System.out.println("Venerdì");
			break;
			
		case 6:
			System.out.println("Sabato");
			break;
			
		case 7:
			System.out.println("Domenica");
			break;
			
		default:
			System.out.println("Valore inserito non valido");
		
		}
		
	}
	
	
	
}
