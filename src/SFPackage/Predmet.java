package SFPackage;
import java.util.ArrayList;

public class Predmet {
	private String imePredmeta, imeProfesora, kratakOpis;
	private ArrayList<Aktivnost> aktivnosti = new ArrayList<>();
	
	public boolean setPredmet(String imePredmeta, String imeProfesora, String kratakOpis) {
		
        if (imePredmeta == null || imePredmeta.isBlank() ||
            imeProfesora == null || imeProfesora.isBlank() ||
            kratakOpis == null || kratakOpis.isBlank()) {

        		return false;
        }
        
		this.imePredmeta = imePredmeta;
		this.imeProfesora = imeProfesora;
		this.kratakOpis = kratakOpis;
		
		return true;
	}
	
	public String getPredmet() {
		return imePredmeta;
	}
	
	public String getProfesor() {
		return imeProfesora;
	}
	
	public String getOpis() {
		return kratakOpis;
	}
	
    public void dodajAktivnost(Aktivnost aktivnost) {
        aktivnosti.add(aktivnost);
    }

    public ArrayList<Aktivnost> getAktivnosti() {
        return aktivnosti;
    }
}
