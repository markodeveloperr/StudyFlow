package SFPackage;
import java.util.Random;

public class Messages {
	Random random = new Random();
	
	public String getWelcomeMessage() {
		int randomBroj = random.nextInt(5);
		
		switch(randomBroj) {
			case 0: return ", sta cemo danas da radimo?"; 
			case 1: return ", da li si spreman za ucenje?";
			case 2: return ", hajde da zavrsimo neke zadatke!";
			case 3: return ", imas jos aktivnosti za dodavanje?";
			case 4: return " :D";
		}
		
		return "\n"; //Switch nema zagarantovani return pa pravi grešku, zato imamo ovo
	}
	
	public String getExitMessage() {
		int randomBroj = random.nextInt(5);
		
		switch(randomBroj) {
			case 0: return " nemoj zaboraviti da se vratis!"; 
			case 1: return " danas je bio dug dan, odmori malo!";
			case 2: return " jedva cekam da ponovo ucimo nesto!";
			case 3: return " obrati paznju na san i pij vode!";
			case 4: return " neeee, tek smo se zagrejaliii!";
		}
		
		return "\n"; //Switch nema zagarantovani return pa pravi grešku, zato imamo ovo
	}
}