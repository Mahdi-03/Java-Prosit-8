package tn.esprit.gestionZoo.Entites;

import tn.esprit.gestionZoo.Exceptions.ZooFullException;

public class Zoo {
    Aquatic[] aquaticAnimals;
   private Animal[] animals;
    private String name;
    private String city;
   private final int NBRCAGES=25;
   private int nbrA=0;
   private int nbraq=0;

    public Zoo(String name, String city) {
        this.name = name;
        this.city = city;
        animals = new Animal[NBRCAGES];
        aquaticAnimals= new Aquatic[10];

    }
public void addAquaticAnimal(Aquatic aquatic){

        aquaticAnimals[nbraq]=aquatic;
        nbraq++;
}
    public void display(){
        System.out.println("Name : " +name + " \n" + "City :" + city);
    }

    @Override
    public String toString() {
        String s1,s2="";
String s3 = "";
        s1= "Name : " +name + " \n" + "City :" + city ;
    for(int i=0; i<nbrA; i++){
        s2+=animals[i].toString() + "\n";
    }

for(int i=0;i<nbraq;i++){
    s3+=aquaticAnimals[i].toString();
}

    return s1+"\n"+ s2 +"\n" + s3 +"\n";

    }

   public void addAnimal(Animal animal) throws ZooFullException  {
        if(isZooFull()){
            throw new ZooFullException("le zoo est plein !");
        }


        if (searchAnimal(animal) == -1 & nbrA!=NBRCAGES) {
            animals[nbrA] = animal;
            nbrA++;

        }

    }

   public int searchAnimal(Animal animal){
        int indice =-1;

        for(int i=0; i<nbrA; i++){
            if(animals[i].getName()==animal.getName()){
                indice = i;
            }
        }

        return indice;
    }

       public boolean removeAnimal(Animal animal){
        int indice =searchAnimal(animal);
        if(indice==-1){
            return false;
        }
        for(int i=0; i<nbrA; i++){
            animals[i]=animals[i+1];
        }
        animals[nbrA-1]=null;
        nbrA--;
        return true;
    }

   public boolean isZooFull() {
        if(nbrA==NBRCAGES){
            return true;
        }
        return false;
    }
  public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        if(z1.nbrA>z2.nbrA){
            return z1;

        }
        return z2;
    }

    public Animal[] getAnimals() {
        return animals;
    }

    public void setAnimals(Animal[] animals) {
        this.animals = animals;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name.length() == 0){
            System.out.println("le nom est invalide");
        }
        this.name = name;
    }

    public int getNbrA() {
        return nbrA;
    }

    public void setNbrA(int nbrA) {
        this.nbrA = nbrA;
    }
    public int getNBRCAGES() {
        return NBRCAGES;
    }


    public float maxSwimmingDepth(){
        float max=0;

        for(int i=0;i<nbraq;i++){
            if(aquaticAnimals[i] instanceof Pingouin){
                if(((Pingouin) aquaticAnimals[i]).getSwimmingDepth()>max){
                    max = ((Pingouin) aquaticAnimals[i]).getSwimmingDepth();
                }
            }
        }

        return max;
    }

    public void displayNumber(){

        int nbrP=0;
        int nbrD=0;

        for(int i=0;i<nbraq;i++){
            if(aquaticAnimals[i] instanceof  Pingouin){
                nbrP++;
            } else if (aquaticAnimals[i] instanceof Dolphin) {

            nbrD++;
        }}
        System.out.println("le nombre des Pingouins est : " + nbrP+"\n"+
                "Le nombre des Dauphins est : " + nbrD);
    }
}
