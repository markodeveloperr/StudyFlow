package SFPackage;
import java.util.Scanner;

public class Main {
	
	static Scanner myInput = new Scanner(System.in);
	
    public static void main(String[] args) {

    	int odabir = -1;
    	Messages mfu = new Messages(); //Kreiranje objekta za Exit Message
    	ShellCleaner sc = new ShellCleaner(); //Kreiranje objekta za reset shell-a
    	
    	ListaPredmeta listaPredmeta = new ListaPredmeta();
    	
    	while(odabir != 0) {
    	
    		sc.clearShell();
    		
    		System.out.println("──────────────────────────────────────────────────");
    		System.out.println(Colors.CYAN + " ____  _             _       _____ _");
    		System.out.println("/ ___|| |_ _   _  __| |_   _|  ___| | _____      __");
    		System.out.println("\\___ \\| __| | | |/ _` | | | | |_  | |/ _ \\ \\ /\\ / /");
    		System.out.println(" ___) | |_| |_| | (_| | |_| |  _| | | (_) \\ V  V /");
    		System.out.println("|____/ \\__|\\__,_|\\__,_|\\__, |_|   |_|\\___/ \\_/\\_/");
    		System.out.println("                       |___/");
    		System.out.println(Colors.RESET + "──────────────────────────────────────────────────\n");
	
	        System.out.println(Colors.CYAN + "> " + Colors.WHITE + "Zdravo" +  mfu.getWelcomeMessage() + "\n" + Colors.RESET);   

	        System.out.println(Colors.CYAN + "> " + Colors.WHITE + "Predmeti " + Colors.CYAN + "-----------------\n");
	        System.out.println(Colors.GREEN + "  [" + Colors.WHITE + "1" + Colors.GREEN + "]" + Colors.RESET + "  Dodaj predmet");
	        System.out.println(Colors.GREEN + "  [" + Colors.WHITE + "2" + Colors.GREEN + "]" + Colors.RESET + "  Lista predmeta\n");
	        
	        System.out.println(Colors.CYAN + "> " + Colors.WHITE + "Ostale opcije " + Colors.CYAN + "------------\n");
	        System.out.println(Colors.RED + "  [" + Colors.WHITE + "0" + Colors.RED + "]" + Colors.RESET + "  Izadji\n");

	        System.out.println("──────────────────────────────────────────────────\n");
	        System.out.print(Colors.GREEN + ">" + Colors.WHITE + " Vas odabir: " + Colors.RESET);
	        
	        odabir = myInput.nextInt();
	        myInput.nextLine(); //Trošimo preostali enter iz Int-a
	        
	        switch(odabir) {
	        	
	        	//--------------------------------------------------------------------------------------------------------------
	        	case 1: 
	        		sc.clearShell(); 
	        		System.out.println("─────────────── " + Colors.CYAN + "Dodavanje predmeta" + Colors.RESET + " ───────────────\n");
	        		
	        		Predmet predmet = new Predmet();
	        		
	        		System.out.print(Colors.CYAN + "> " + Colors.WHITE + "Ime predmeta: " + Colors.RESET);
	        		String imePredmeta = myInput.nextLine();
	        		System.out.print("\n");
	        		
	        		System.out.print(Colors.CYAN + "> " + Colors.WHITE + "Ime profesora: " + Colors.RESET);
	        		String imeProfesora = myInput.nextLine();
	        		System.out.print("\n");
	        		
	        		System.out.print(Colors.CYAN + "> " + Colors.WHITE + "Kratak opis predmeta:\n\n  " + Colors.RESET);
	        		String kratakOpis = myInput.nextLine();
	        		System.out.print("\n");
	        		
	        		System.out.println("──────────────────────────────────────────────────\n");
	        		
	        		if (predmet.setPredmet(imePredmeta, imeProfesora, kratakOpis)) {
	        		    listaPredmeta.dodajPredmet(predmet);
	        		    System.out.print(Colors.GREEN + ">" + Colors.WHITE + " Uspesno ste uneli predmet!" + Colors.RESET);
		        		
	        		} 
	        		else {

	        		    System.out.println(Colors.RED + "[ERROR] " + Colors.RESET + "Morate uneti sve podatke!");	                    

	        		}
	        		
	        		myInput.nextLine();
	        		
	        		break;
	            
	        	//--------------------------------------------------------------------------------------------------------------	
	        	case 2: 
	        		sc.clearShell(); 
	        		System.out.println("───────────────── " + Colors.CYAN + "Lista predmeta" + Colors.RESET + " ─────────────────\n");
	        		
	        	    if (listaPredmeta.prikaziPredmete()) {
	        	    	myInput.nextLine();
	        	        break;
	        	    }
	        	    
	    	        System.out.println(Colors.GREEN + "  [" + Colors.WHITE + "1" + Colors.GREEN + "]" + Colors.RESET + "  Dodaj aktivnost");
	    	        System.out.println(Colors.GREEN + "  [" + Colors.WHITE + "2" + Colors.GREEN + "]" + Colors.RESET + "  Detalji predmeta\n");
	    	        System.out.println(Colors.RED + "  [" + Colors.WHITE + "3" + Colors.RED + "]" + Colors.RESET + "  Obrisi predmet\n");
	    	        System.out.println(Colors.YELLOW + "  [" + Colors.WHITE + "0" + Colors.YELLOW + "]" + Colors.RESET + "  Vrati se u meni\n");
	        	    
	    	        System.out.println("──────────────────────────────────────────────────\n");
	    	        
	    	        System.out.print(Colors.GREEN + ">" + Colors.WHITE + " Vas odabir: " + Colors.RESET);
	    	        
	    	        int odabirListaPredmeta = myInput.nextInt();
	    	        myInput.nextLine();
	    	        
	    	        switch(odabirListaPredmeta) {
	    	        	case 1: System.out.println("Dodajemo aktivnost neku"); myInput.nextLine(); break;
	    	        		
	    	        	case 2: 
	    	        	    System.out.print(Colors.GREEN + ">" + Colors.WHITE + " Redni broj predmeta: " + Colors.RESET);

	    	        	        int redniBrojPredmeta1 = myInput.nextInt();
	    	        	        myInput.nextLine();

	    	        	        sc.clearShell(); 
	    	        	        listaPredmeta.detaljiPredmeta(redniBrojPredmeta1 - 1);
	    	        	        break;
	    	        	
	    	        	case 3: 
	    	        		System.out.print(Colors.GREEN + ">" + Colors.WHITE + " Redni broj predmeta: " + Colors.RESET); 
	    	        		int redniBrojPredmeta2 = myInput.nextInt();
	    	        		myInput.nextLine();

	    	        		if (listaPredmeta.obrisiPredmet(redniBrojPredmeta2-1)) {
	    	        		    System.out.println(Colors.GREEN + ">" + Colors.WHITE + " Uspesno ste obrisali predmet!" + Colors.RESET);
	    	        		}
	    	        		
	    	        		else {
	    	        		    System.out.println(Colors.RED + "\n[ERROR] " + Colors.RESET + "Ne postoji predmet sa tim rednim brojem!");
	    	        		    myInput.nextLine();
	    	        		}
	    	        		
	    	        		break;
	    	        	    
	    	        		
	    	        	case 0: break;
	    	        		
	    	        	default:
	    	        		System.out.println(Colors.RED + "\n[ERROR] " + Colors.RESET + "Odabrali ste nepostojacu opciju!");
	    	        		myInput.nextLine(); 
	    	        		break;
	    	        }
	    	        
	    	        myInput.nextLine();
	    	        
	    	        break;
	        		
	        	//--------------------------------------------------------------------------------------------------------------
	        	
	        	case 0: sc.clearShell(); System.out.println(Colors.WHITE + "Izlazak iz programa..." + mfu.getExitMessage()); break;
	        	
	        	default: System.out.println(Colors.RED + "\n[ERROR] " + Colors.RESET + "Odabrali ste nepostojacu opciju!"); 
	        	myInput.nextLine();
	        	break;
	        }
    	}
        
    }
}