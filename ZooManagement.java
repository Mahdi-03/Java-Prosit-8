package tn.esprit.gestionZoo.main;
import tn.esprit.gestionZoo.Entites.*;
import tn.esprit.gestionZoo.Exceptions.*;


public class ZooManagement {

    public static void main(String[] args) throws InvalidAgeException {

        Animal lion = new Animal();

        lion.setName("symba");

try {
    lion.setAge(3);
}catch (InvalidAgeException e) {
    e.printStackTrace();
}



        lion.setFamily("LionF");
        lion.setMammal(true);

        Zoo z1 = new Zoo("Friguia", "Tunis");

        //  z1.display();

        //System.out.println(z1);

        //System.out.println(z1.toString());


            Animal mouse = new Animal("Fmouse", "sousou", 1, true);
            System.out.println(z1.searchAnimal(mouse));

            try {
                z1.addAnimal(mouse);

            }catch (ZooFullException e) {
                e.printStackTrace();
            }






            Animal cat = new Animal("Fcat", "mimi", 2, true);
            try {
                z1.addAnimal(cat);
            }catch (ZooFullException e) {
                e.printStackTrace();
            }

            Animal dog = new Animal("Fdog", "bobi", 3, true);
            try{z1.addAnimal(dog);
    }catch (ZooFullException e) {
        e.printStackTrace();
    }


        System.out.println(z1.toString());



        //System.out.println(z1.removeAnimal(cat));

        System.out.println(z1);

        Zoo z2 = new Zoo("zzzzz", "Tunis");
        System.out.println(Zoo.comparerZoo(z1, z2));
        try{z2.addAnimal(mouse);
    }catch (ZooFullException e) {
        e.printStackTrace();
    }
        Pingouin pp = new Pingouin("pF", "pipo", 2, true, "sea", 3.8f);
        Dolphin d1 = new Dolphin("DF", "dido", 5, true, "sea", 6.6f);
        // Aquatic aq = new Aquatic("aq","qq",4,true,"sea");
        Pingouin pp2 = new Pingouin("pF", "pipo", 2, true, "seaF", 9.8f);

        System.out.println(pp);
        System.out.println(d1);
        // System.out.println(aq);

        //pp.swim();
        d1.swim();
        //  aq.swim();

        System.out.println("\n*****prosit 6 ********\n");

        z1.addAquaticAnimal(pp);
        z1.addAquaticAnimal(pp2);
        z1.addAquaticAnimal(d1);

        System.out.println(z1);

        System.out.println(z1.maxSwimmingDepth());

z1.displayNumber();
d1.eatMeat(Food.MEAT);
pp.eatMeat(Food.PLANT);
Terrestrial terrestrial = new Terrestrial("TF", "Toto", 4, true, 4);
terrestrial.eatMeat(Food.MEAT);
terrestrial.eatPlant(Food.PLANT);
terrestrial.eatPlantAndMeat(Food.BOTH);
    }}
