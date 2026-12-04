package SFPackage;

public class Predmet {
	private String imePredmeta, imeProfesora, kratakOpis;
	
	public void setPredmet(String imePredmeta, String imeProfesora, String kratakOpis){
		this.imePredmeta = imePredmeta;
		this.imeProfesora = imeProfesora;
		this.kratakOpis = kratakOpis;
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
	
}
