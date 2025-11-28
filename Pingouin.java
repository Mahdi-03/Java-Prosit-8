package tn.esprit.gestionZoo.Entites;

import tn.esprit.gestionZoo.Exceptions.InvalidAgeException;

public class Pingouin extends Aquatic {
    private float swimmingDepth;
    public Pingouin() {}


    public Pingouin(String family, String name, int age, boolean isMammal, String habitat, float swimmingDepth) throws InvalidAgeException {
        super(family, name, age, isMammal, habitat);
        this.swimmingDepth = swimmingDepth;
    }

    @Override
    public String toString() {
        return super.toString() + "\n\tSwimming Depth: " + swimmingDepth;
    }

    @Override
    public void swim() {
        System.out.println("Pingouin swimming ");
    }


    public float getSwimmingDepth() {
        return swimmingDepth;
    }

    public void setSwimmingDepth(float swimmingDepth) {
        this.swimmingDepth = swimmingDepth;
    }
}
