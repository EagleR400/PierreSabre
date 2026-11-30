package personnages;

public class Yakuza extends Humain {
	private String clan;
	private int reputation = 0;
	
	public Yakuza(String nom, String boissonFavorite, int quantiteArgent, String clan) {
		super(nom, boissonFavorite, quantiteArgent);
		this.clan = clan;
	}
	
	public int getReputation() {
		return reputation;
	}

	public void extorquer(Commercant victime) {
		parler("Tiens, tiens, ne serait-ce pas un faible marchand qui passe par là ?");
		parler(victime.getNom()+", si tu tiens à la vie donne moi ta bourse !");
		int argent = victime.seFaireExtorquer();
		gagnerArgent(argent);
		reputation += 1;
		parler("J'ai piqué les "+argent+" sous de "+victime.getNom()+", ce qui me fait "+quantiteArgent+" sous dans ma poche. Hi ! Hi !");
	}
	
	public int perdre() {
		int argent = quantiteArgent;
		perdreArgent(argent);
		reputation -= 1;
		parler("J'ai perdu mon duel et mes "+argent+" sous, snif... J'ai déshonnoré le clan de "+clan);
		return argent;
	}
	
	public int gagner(int gain) {
		quantiteArgent += gain;
		reputation += 1;
		parler("Ce ronin pensait vraiment battre "+nom+" du clan de "+clan+" ? Je l'ai dépouillé de ses "+gain+" sous.");
		return quantiteArgent;
		
	}
	
}
