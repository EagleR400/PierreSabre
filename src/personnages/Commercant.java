package personnages;

public class Commercant extends Humain {

	public Commercant(String nom, int quantiteArgent) {
		super(nom, "thé", quantiteArgent);
	}
	
	public int seFaireExtorquer() {
		int argentPerdu = quantiteArgent;
		quantiteArgent = 0;
		parler("J'ai tout perdu ! Le monde est vraiment trop injuste...");
		return argentPerdu;
	}
	
	public void recevoir(int argent) {
		quantiteArgent += argent;
		parler(argent+" sous ! Je te remercie généreux donateur !");
	}
	
}
