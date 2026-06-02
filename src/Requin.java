public class Requin extends Animal implements Nourrissable {

    private String typeRequin;
    private double longueur;

    public Requin(String nom, int age, double poids, String typeRequin, double longueur) {
        super(nom, age, poids, "Poisson");
        this.typeRequin = typeRequin;
        this.longueur = longueur;
    }

    @Override
    public void faireDuBruit() {
        System.out.println(getNom() + " reste silencieux...");
    }

    public void nager() {
        System.out.println(getNom() + " nage silencieusement...");
    }

    @Override
    public void manger(String nourriture) {
        System.out.println(getNom() + " mange : " + nourriture);
    }

    @Override
    public double getRationJournaliere() {
        return getPoids() * 0.03;
    }

    @Override
    public String toString() {
        return super.toString() + " | Type : " + typeRequin + " | Longueur : " + longueur + " m";
    }
}