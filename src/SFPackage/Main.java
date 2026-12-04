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
	        
	        /*
	        System.out.println(Colors.CYAN + "> " + Colors.WHITE + "Aktivnosti " + Colors.CYAN + "---------------\n");
	        System.out.println(Colors.GREEN + "  [" + Colors.WHITE + "1" + Colors.GREEN + "]" + Colors.RESET + "  Dodaj zadatak");
	        System.out.println(Colors.GREEN + "  [" + Colors.WHITE + "2" + Colors.GREEN + "]" + Colors.RESET + "  Lista zadataka\n");
	        
	        System.out.println(Colors.GREEN + "  [" + Colors.WHITE + "3" + Colors.GREEN + "]" + Colors.RESET + "  Dodaj kolokvijum");
	        System.out.println(Colors.GREEN + "  [" + Colors.WHITE + "4" + Colors.GREEN + "]" + Colors.RESET + "  Lista kolokvijuma\n");
	        
	        System.out.println(Colors.GREEN + "  [" + Colors.WHITE + "5" + Colors.GREEN + "]" + Colors.RESET + "  Dodaj ispit");
	        System.out.println(Colors.GREEN + "  [" + Colors.WHITE + "6" + Colors.GREEN + "]" + Colors.RESET + "  Lista ispita\n");
	        */
	        
	        System.out.println(Colors.CYAN + "> " + Colors.WHITE + "Predmeti " + Colors.CYAN + "-----------------\n");
	        System.out.println(Colors.GREEN + "  [" + Colors.WHITE + "7" + Colors.GREEN + "]" + Colors.RESET + "  Dodaj novi predmet");
	        System.out.println(Colors.GREEN + "  [" + Colors.WHITE + "8" + Colors.GREEN + "]" + Colors.RESET + "  Obrisi predmet");
	        System.out.println(Colors.GREEN + "  [" + Colors.WHITE + "9" + Colors.GREEN + "]" + Colors.RESET + "  Lista predmeta\n");
	        
	        
	        System.out.println(Colors.CYAN + "> " + Colors.WHITE + "Ostale opcije " + Colors.CYAN + "------------\n");
	        System.out.println(Colors.RED + "  [" + Colors.WHITE + "0" + Colors.RED + "]" + Colors.RESET + "  Izadji\n");

	        System.out.println("──────────────────────────────────────────────────\n");
	        System.out.print(Colors.GREEN + ">" + Colors.WHITE + " Vas odabir: " + Colors.RESET);
	        
	        odabir = myInput.nextInt();
	        myInput.nextLine(); //Trošimo preostali enter iz Int-a
	        
	        switch(odabir) {
	        	case 1:
	        	
	        	//--------------------------------------------------------------------------------------------------------------
	        	case 2: 
	        		sc.clearShell(); 
	        		System.out.println("Opcija 1"); 
	        		myInput.nextLine(); break; //Fix enter
	        	
	        	case 3: sc.clearShell(); System.out.println("Opcija 3"); myInput.nextLine(); break; //Fix enter
	        	
	        	//--------------------------------------------------------------------------------------------------------------
	        	case 4: 
	        		sc.clearShell(); 
	        		System.out.println("─────────────── " + Colors.CYAN + "Dodavanje predmeta" + Colors.RESET + " ───────────────\n");
	        		
	        		Predmet predmet = new Predmet();
	        		
	        		System.out.print(Colors.CYAN + "> " + Colors.WHITE + "Ime predmeta: " + Colors.RESET);
	        		String imePredmeta = myInput.nextLine();
	        		System.out.print("\n");
	        		
	        		System.out.print(Colors.CYAN + "> " + Colors.WHITE + "Ime profesora: " + Colors.RESET);
	        		String imeProfesora = myInput.nextLine();
	        		System.out.print("\n");
	        		
	        		System.out.println("──────────────────────────────────────────────────\n");
	        		
	        		System.out.print(Colors.CYAN + "> " + Colors.WHITE + "Kratak opis predmeta:\n\n  " + Colors.RESET);
	        		String kratakOpis = myInput.nextLine();
	        		System.out.print("\n");
	    
	        		predmet.setPredmet(imePredmeta, imeProfesora, kratakOpis);
	        		
	        		System.out.println("──────────────────────────────────────────────────\n");
	        		
	        		listaPredmeta.dodajPredmet(predmet);
	        		
	        		System.out.print(Colors.GREEN + ">" + Colors.WHITE + " Uspesno ste uneli predmet!" + Colors.RESET);
	        		
	        		myInput.nextLine();
	        		
	        		break;
	            
	        	//--------------------------------------------------------------------------------------------------------------	
	        	case 5: 
	        		sc.clearShell(); 
	        		System.out.println("───────────────── " + Colors.CYAN + "Lista predmeta" + Colors.RESET + " ─────────────────\n");
	        		
	        		if (listaPredmeta.getPredmeti().isEmpty()) {
	        			System.out.print(Colors.RED + "[ERROR] " + Colors.RESET + "Nema predmeta u listi, prazna je!");
	        		}
	        		
	        		else {
	        			int i = 1;
	        			for (Predmet p : listaPredmeta.getPredmeti()){
	        				System.out.printf(Colors.CYAN + "%d. " + Colors.WHITE + "Predmet: " + p.getPredmet() + "\n   Profesor: " + p.getProfesor() + "\n" + Colors.RESET, i);
	        				System.out.println("\n------------------------\n");
	        				i++;
	        			}
	        		}
	        		
	        		myInput.nextLine(); break; 
	        		

	            
	        	//--------------------------------------------------------------------------------------------------------------
	        	
	        	case 0: sc.clearShell(); System.out.println(Colors.WHITE + "Izlazak iz programa..." + mfu.getExitMessage()); break;
	        }
    	}
        
    }
}