package personnages;

public class Humain {
	protected String nom;
	protected String boissonFavorite;
	protected int quantiteArgent;
	
	public Humain(String nom, String boissonFavorite, int quantiteArgent) {
		this.nom = nom;
		this.boissonFavorite = boissonFavorite;
		this.quantiteArgent = quantiteArgent;
	}

	public String getNom() {
		return nom;
	}

	public int getQuantiteArgent() {
		return quantiteArgent;
	}
	
	protected void parler(String texte) {
		System.out.println("("+getNom()+") - "+texte);
	}
	
	public void direBonjour() {
		parler("Bonjour ! Je m'appelle "+getNom()+" et j'aime boire du "+boissonFavorite+".");
	}
	
	public void boire() {
		parler("Mmmm, un bon verre de "+boissonFavorite+" ! GLOUPS !");
	}
	
	protected void gagnerArgent(int gain) {
		quantiteArgent += gain;
	}
	
	protected void perdreArgent(int perte) {
		quantiteArgent -= perte;
		if (quantiteArgent < 0) {
			quantiteArgent = 0;
		}
	}
	
	public void acheter(String bien, int prix) {
		String texte;
		if (quantiteArgent < prix) {
			texte = "Je n'ai plus que "+quantiteArgent+" sous en poche, Je ne peux même pas m'offrir "+bien+" à "+prix+" sous.";
		} else {
			texte = "J'ai "+quantiteArgent+" sous en poche. Je vais pouvoir m'offrir "+bien+" à "+prix+" sous.";
			perdreArgent(prix);
		}
		parler(texte);
	}
	
}
