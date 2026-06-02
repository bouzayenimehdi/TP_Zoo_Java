public class Main {

    public static void main(String[] args) {

        Enclos savane = new Enclos("Savane Africaine", "Mammiferes", 4);
        Enclos aquarium = new Enclos("Grand Aquarium", "Poissons", 3);
        Enclos voliere = new Enclos("Voliere Tropicale", "Oiseaux", 5);

        Lion simba = new Lion("Simba", 5, 190.0, "Africain");
        Lion nala = new Lion("Nala", 4, 135.0, "Berbere");

        Perroquet coco = new Perroquet("Coco", 3, 0.4, "Vert", "Bonjour");
        Perroquet rio = new Perroquet("Rio", 2, 0.5, "Rouge", "Ola");

        Requin jaws = new Requin("Jaws", 10, 680.0, "Grand Blanc", 5.5);

        savane.ajouterAnimal(simba);
        savane.ajouterAnimal(nala);
        aquarium.ajouterAnimal(jaws);
        voliere.ajouterAnimal(coco);
        voliere.ajouterAnimal(rio);

        System.out.println("\n=== BIENVENUE AU ZOO ===");

        savane.afficherAnimaux();
        aquarium.afficherAnimaux();
        voliere.afficherAnimaux();

        savane.reveillerAnimaux();
        aquarium.reveillerAnimaux();
        voliere.reveillerAnimaux();

        Animal[] tousLesAnimaux = {simba, nala, coco, rio, jaws};

        System.out.println("\n=== Nourrissage du soir ===");

        for (Animal animal : tousLesAnimaux) {
            if (animal instanceof Nourrissable) {
                Nourrissable n = (Nourrissable) animal;
                n.manger("sa nourriture habituelle");
                n.afficherRegime();
            }
        }
    }
}