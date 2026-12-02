package dic02_esercizi;

public class Clock {

	double currentTime;
	int ore = (int)currentTime;
	double minuti = currentTime-ore;
	
	public void displayPartOfDay() {
		
		if (ore < 0 || ore > 23 || minuti < 0 || minuti > 59) {
			
			System.out.println("L'orario fornito è errato");
			
		}	else if (ore >= 6 && ore < 12) {
			
				System.out.println("Mattina");
			
			}	else if ( ore >= 12 && ore < 18) {
			
					System.out.println("Pomeriggio");
			
				}	else if (ore >= 18 && ore < 23) {
			
						System.out.println("Sera");
			
					}	else {
			
							System.out.println("Notte");
			
						}
		
	}
}
