package tn.esprit.gestionzoo.entities;

public class AnimalAquatique extends Animal{
    private String habitat ;
    public AnimalAquatique(String family , String name , int age , boolean isMammal , String habitat) {
        super(family , name , age , isMammal);
        this.habitat = habitat;
    }
    public String getHabitat() {
        return habitat;
    }
    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }
    /*public void swim()
    {
     System.out.println("Animal Aquatique");
    }
    */

    @Override
    public String toString() {
        return super.toString() + " ,habitat=" + habitat ;
    }
    public void swim(){
        System.out.println("this acquatic animal is swimming");
    }


}
