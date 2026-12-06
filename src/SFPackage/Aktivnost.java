package SFPackage;
import java.time.LocalDate;

public abstract class Aktivnost implements StatusUpdate {
	private String nazivAktivnosti, opisAktivnosti, prioritetAktivnosti; 
	private int ulozenoVremeAktivnosti;
	private LocalDate datumDodavanjaAktivnosti, rokAktivnosti, datumIzvrsenjaAktivnosti;
	private boolean statusAktivnosti = false;
	
	//Setteri
    public boolean setRok(LocalDate rok) {
        if (rok == null || rok.isBefore(LocalDate.now())) {
            return false;
        }

        this.rokAktivnosti = rok;
        return true;
    }
    
    public boolean setPrioritet(String prioritet) {
        if (prioritet == null || prioritet.isBlank()) {
            return false;
        }

        this.prioritetAktivnosti = prioritet;
        return true;
    }
	
	//Getteri
	public LocalDate getRok() {
		return rokAktivnosti;
	};
	
	public String getPrioritet() {
		return prioritetAktivnosti;
	};
	
	public int getUlozenoVreme() {
		return ulozenoVremeAktivnosti;
	};
	
	public boolean getStatus() {
		return statusAktivnosti;
	};
	
	//Metode
    public void azurirajVremeRada(int sati) {
        ulozenoVremeAktivnosti += sati;
    }
	
    @Override
    public void zavrsiAktivnost() {
        statusAktivnosti = true;
        datumIzvrsenjaAktivnosti = LocalDate.now();
    }
    
	//Abstraktne metode koje moraju imati klase koje nasledjuju ovu klasu
	public abstract void prikaziDetalje();
}
