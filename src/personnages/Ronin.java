package personnages;

public class Ronin extends Humain {
	private int honneur = 1;

	public Ronin(String nom, String boissonFavorite, int quantiteArgent) {
		super(nom, boissonFavorite, quantiteArgent);
	}
	
	public void donner(Commercant beneficiaire) {
		int argent = quantiteArgent / 10;
		parler(beneficiaire.getNom()+", prends ces "+argent+" sous.");
		perdreArgent(argent);
		beneficiaire.recevoir(argent);
	}
	
}
