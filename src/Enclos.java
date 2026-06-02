import java.util.ArrayList;
import java.util.List;

public class Enclos {

    private String nom;
    private String type;
    private int capaciteMax;
    private List<Animal> animaux;

    public Enclos(String nom, String type, int capaciteMax) {
        this.nom = nom;
        this.type = type;
        this.capaciteMax = capaciteMax;
        this.animaux = new ArrayList<>();
    }

    public boolean ajouterAnimal(Animal animal) {
        if (animaux.size() < capaciteMax) {
            animaux.add(animal);
            System.out.println(animal.getNom() + " ajoute a l'enclos " + nom);
            return true;
        } else {
            System.out.println("L'enclos " + nom + " est plein !");
            return false;
        }
    }

    public void reveillerAnimaux() {
        System.out.println("\n=== Reveil de l'enclos " + nom + " ===");

        for (Animal animal : animaux) {
            animal.faireDuBruit();
        }
    }

    public void afficherAnimaux() {
        System.out.println("\nEnclos [" + type + "] " + nom +
                " (" + animaux.size() + "/" + capaciteMax + ")");

        for (Animal animal : animaux) {
            System.out.println("- " + animal);
        }
    }
}