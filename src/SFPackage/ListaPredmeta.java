package SFPackage;
import java.util.ArrayList;

public class ListaPredmeta {
	private ArrayList<Predmet> predmeti = new ArrayList<>();
	
	public void dodajPredmet(Predmet predmet) {
		predmeti.add(predmet);
	}
	
	public ArrayList<Predmet> getPredmeti() {
		return predmeti;
	}
	
	public boolean prikaziPredmete() {

        if (predmeti.isEmpty()) {
            System.out.println(Colors.RED + "[ERROR] " + Colors.RESET + "Nema predmeta u listi, prazna je!\n");
            System.out.println("──────────────────────────────────────────────────\n");
            return true;
        }

        int i = 1;

        for (Predmet p : predmeti) {
            System.out.printf(Colors.CYAN + "%d. " + Colors.WHITE + "Predmet: " + p.getPredmet() + "\n   Profesor: " + p.getProfesor() + "\n\n" + Colors.RESET, i);
            i++;
        }
        
        System.out.println("──────────────────────────────────────────────────\n");
        
        return false;
    }
	
	public void detaljiPredmeta(int index) {

	    if (index < 0 || index >= predmeti.size()) {
	        System.out.println(Colors.RED + "[ERROR] " + Colors.RESET + "Ne postoji predmet sa tim rednim brojem!");
	        return;
	    }

	    Predmet p = predmeti.get(index);
	    System.out.println("\n─────────────── " + Colors.CYAN + "Detalji predmeta" + Colors.RESET + " ───────────────\n");
	    System.out.println(Colors.CYAN + "Predmet: " + Colors.WHITE + p.getPredmet());
	    System.out.println(Colors.CYAN + "Profesor: " + Colors.WHITE + p.getProfesor());
	    System.out.println(Colors.CYAN + "\nOpis: " + Colors.WHITE + p.getOpis() + Colors.RESET);
	    System.out.println("\n──────────────────────────────────────────────────\n");
	}
	
	public boolean obrisiPredmet(int index) {
		if (index < 0 || index >= predmeti.size()) {
			return false;
		}
		
		predmeti.remove(index);
		return true;
	}

}