package tn.esprit.gestionZoo.Entites;


import tn.esprit.gestionZoo.Exceptions.InvalidAgeException;

public class Animal {

   private String family;

    private String name;

   private int age;

   private boolean isMammal;
public Animal(){}

    public Animal(String family, String name, int age, boolean isMammal) throws InvalidAgeException {
        this.family = family;
        this.name = name;
        if(age < 0 ){
            throw new InvalidAgeException("l'age est negatif");
        }else{
        this.age = age;
        this.isMammal = isMammal;
    }}

    @Override
    public String toString() {
        return "Animal{" +
                "age=" + age +
                ", family='" + family + '\'' +
                ", name='" + name + '\'' +
                ", isMammal=" + isMammal +
                '}';
    }

    public String getFamily() {
    return family;
    }
    public void setFamily(String family) {
    this.family = family;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) throws InvalidAgeException {

    if(age < 0 ){
        throw new InvalidAgeException("l'age est negatif");
    }else{
        this.age = age;
    }}

    public boolean isMammal() {
        return isMammal;
    }

    public void setMammal(boolean mammal) {
        isMammal = mammal;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
