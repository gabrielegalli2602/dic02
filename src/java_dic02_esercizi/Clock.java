package java_dic02_esercizi;

public class Clock {

	double currentTime;
	
	public void displayPartOfDay() {
		
		if (currentTime >= 6 && currentTime <= 11.59) {
			
			System.out.println("Mattina");
			
		}	else if (currentTime >= 12 && currentTime <= 17.59) {
			
				System.out.println("Pomeriggio");
			
			}	else if (currentTime >= 18 && currentTime <= 22.59) {
			
					System.out.println("Sera");
			
				}	else if (currentTime >= 23 && currentTime <= 23.59 || currentTime >= 0 && currentTime <= 5.59) {
			
						System.out.println("Notte");
			
					}	else {
						
							System.out.println("L'orario fornito è errato");
						
						}
		
	}
}
