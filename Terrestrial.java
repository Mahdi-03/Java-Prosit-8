package tn.esprit.gestionZoo.Entites;

import tn.esprit.gestionZoo.Exceptions.InvalidAgeException;

public class Terrestrial extends Animal implements Omnivore<Food> {
    private int nbrLegs;


    @Override
    public void eatMeat(Food meat) {
        System.out.println(getName() + " eats meat: " + meat);
    }

    @Override
    public void eatPlant(Food plant) {
        System.out.println(getName() + " eats plant: " + plant);
    }

    @Override
    public void eatPlantAndMeat(Food food) {
        System.out.println(getName() + " eats both: " + food);
    }

    public Terrestrial(String family, String name, int age, boolean isMammal, int nbrLegs) throws InvalidAgeException {
        super(family, name, age, isMammal);
        this.nbrLegs = nbrLegs;
    }
}
