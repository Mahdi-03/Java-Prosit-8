package tn.esprit.gestionZoo.Entites;

public interface Omnivore <T> extends Carnivore<T>, Herbivore<T> {
    void eatPlantAndMeat(T food);
}
