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
	
	public boolean  obrisiPredmet(int index) {
		if (index < 0 || index >= predmeti.size()) {
			return false;
		}
		
		predmeti.remove(index);
		return true;
	}

}

