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
	
	public void provoquer(Yakuza adversaire) {
		parler("Je t'ai retrouvé vermine, tu vas payer pour ce que tu as fait à ce pauvre marchand !");
		int force = honneur * 2;
		int argent;
		if (force >= adversaire.getReputation()) {
			argent = adversaire.getQuantiteArgent();
			gagnerArgent(argent);
			honneur += 1;
			parler("Je t'ai eu petit yakusa !");
			adversaire.perdre();
		} else {
			honneur -= 1;
			if (honneur < 0) {
				honneur = 0;
			}
			argent = getQuantiteArgent();
			perdreArgent(argent);
			parler("J'ai perdu contre ce yakuza, mon honneur et ma bourse en ont pris un coup.");
			adversaire.gagner(argent);
		}
	}
	
}
