package tn.esprit.gestionZoo.Entites;

import tn.esprit.gestionZoo.Exceptions.InvalidAgeException;

import java.util.Objects;

public abstract class Aquatic extends Animal implements Carnivore<Food>{
    String habitat;

    public Aquatic(){}
    public Aquatic(String family, String name, int age, boolean isMammal,String habitat) throws InvalidAgeException {
        super(family, name, age, isMammal);
        this.habitat = habitat;
    }
    @Override
    public void eatMeat(Food meat) {
        if (meat == Food.MEAT) {
            System.out.println("Aquatic animal eats meat.");
        } else {
            System.out.println("Aquatic animal cannot eat this type of food.");
        }
    }

    @Override
    public String toString(){
        return super.toString() + " habitat : " + this.habitat;
    }
public abstract void swim();
    @Override
    public boolean equals(Object obj) {
        if (null == obj) return false;

        if (obj instanceof Aquatic a){

            return getAge() == a.getAge() && getName().equals(a.getName()) && habitat.equals(a.habitat);
        }
        return false;
    }
}
