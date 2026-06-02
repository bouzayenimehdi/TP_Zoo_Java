public class Lion extends Animal implements Nourrissable {

    private String race;

    public Lion(String nom, int age, double poids, String race) {
        super(nom, age, poids, "Felin");
        this.race = race;
    }

    @Override
    public void faireDuBruit() {
        System.out.println(getNom() + " rugit : ROARRR !");
    }

    public void rugir() {
        faireDuBruit();
    }

    @Override
    public void manger(String nourriture) {
        System.out.println(getNom() + " devore : " + nourriture);
    }

    @Override
    public double getRationJournaliere() {
        return getPoids() * 0.04;
    }

    public String getRace() {
        return race;
    }

    @Override
    public String toString() {
        return super.toString() + " | Race : " + race;
    }
}