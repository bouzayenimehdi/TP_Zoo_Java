public class Perroquet extends Animal implements Nourrissable {

    private String couleurPlumage;
    private String motAppris;

    public Perroquet(String nom, int age, double poids, String couleurPlumage, String motAppris) {
        super(nom, age, poids, "Oiseau");
        this.couleurPlumage = couleurPlumage;
        this.motAppris = motAppris;
    }

    @Override
    public void faireDuBruit() {
        System.out.println(getNom() + " dit : " + motAppris + " !");
    }

    public void parler() {
        faireDuBruit();
    }

    @Override
    public void manger(String nourriture) {
        System.out.println(getNom() + " grignote : " + nourriture);
    }

    @Override
    public double getRationJournaliere() {
        return getPoids() * 0.10;
    }

    @Override
    public String toString() {
        return super.toString() + " | Plumage : " + couleurPlumage;
    }
}