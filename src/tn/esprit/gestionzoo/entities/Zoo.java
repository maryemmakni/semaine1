package tn.esprit.gestionzoo.entities;
public class Zoo {
    Animal[]animals; //animals cest le nom du tableau = cest un tableau danimal
    private String name , city ;
    public  int nbrCages;
    private int animalCount;
    Zoo(){} // parametre par defaut
    public Zoo(String name, String city , int nbrCages){
        if (name == null || name.trim().isEmpty()) {
            this.name = "Nom Inconnu"; // Définit un nom par défaut si invalide
            System.out.println("Attention: Le nom du Zoo ne peut pas être vide. Nom initialisé à 'Nom Inconnu'.");
        } else {
            this.name = name;
        }
        this.city=city ;
        this.nbrCages=nbrCages;
        this.animals=new Animal[25];//tableau de maximum 25
        this.animalCount=0;//initilisation a 0

    }
    //getters
    public String getname()
    {return name; }
    public String getcity()
    {return city;}
    public int getNbrCages()
    {return nbrCages;}
    public Animal[] getanimals()
    {return animals ; }
    public int getanimalCount()
        {return animalCount;}


    //setters
    public boolean setname(String name) {
        if (!name.isEmpty() && name!=null) {
            this.name = name;
            return true;
        }else{
            System.out.println("Le nom du zoo ne peut pas être vide !");
            return false;
        }

    }
    public void setcity(){this.city=city;}
    public void setnbrCages(){this.nbrCages=nbrCages;}
    public void setanimals(Animal[] animals){this.animals=animals;}

    public boolean addAnimal(Animal animal){
        if (!isZooFull()){
            if(chercherAnimal(animal)==-1) {
                animals[animalCount] = animal;
                animalCount++;
                return true;

            }
            else{
                System.out.println("l'animal existe deja !!");
                return false;
            }
        }
        else {
            System.out.println("impossible d'ajouter un animal au zoo car il est rempli ");
            return false;
        }
    }

    public int chercherAnimal(Animal animal ){
        for(int i = 0; i < animals.length; i++){
            if (animals[i] != null && animals[i].getname().equals(animal.getname())) {
                return i;
            }
        }
        return -1;
    }

    public boolean removeAnimal(Animal animal){
        if(chercherAnimal(animal)!=-1) {
            for(int i =chercherAnimal(animal); i<animalCount-1; i++){
                animals[i]=animals[i+1];
            }
            animals[animalCount-1]=null;
            animalCount--;
            return true;

        }
        else {
            System.out.println("l'animal n'existe pas !!");
            return false;
        }
    }
    public boolean isZooFull(){
        return animalCount>=nbrCages;
    }
    public  static Zoo comparerZoo(Zoo z1, Zoo z2){
        return (z1.animalCount > z2.animalCount) ? z1 : z2;
    }
    public void displayZoo() // permet laffiche du zoo
    {
        System.out.println(" les informations du zoo ");
        System.out.println("name : " + name);
        System.out.println("city : " + city);
        System.out.println("nombre de cage : " + nbrCages);
        System.out.println("nombre d'animaux : " + animalCount);
    }
    @Override
    public String toString() {
        return "Zoo{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", nbrCages=" + nbrCages +
                ", animalCount=" + animalCount +
                '}';
    }

}