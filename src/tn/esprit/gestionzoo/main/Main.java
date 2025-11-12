//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package tn.esprit.gestionzoo.main;
import tn.esprit.gestionzoo.entities.*;
public class Main {
    public static void main(String[] args) {
      Zoo MyZoo = new Zoo("zoo de tunis","tunis",50);
      Zoo MyZoo2= new Zoo("zoo de sfax ", "sfax",30 );
      //creation de plusieurs animaux en utilisant le constructeur animal=un nouveau objet
      Animal lion = new Animal("felides","simba",5,true);
      Animal elephant = new Animal("elephantides","dumbo",12,true);
      Animal zebra = new Animal("equide","marty",6,true);
      Animal parrot=new Animal("psittacides","alex",4,true);

      /*
      // On ne peut plus afficher le retour (void).
        // On appelle simplement la méthode. Le try/catch est aussi nécessaire ici.
        try {
            System.out.println("Tentative d'ajout de lion (existe deja)...");
            MyZoo.addAnimal(lion); // Affiche "l'animal existe deja !!"
            System.out.println("Tentative d'ajout de elephant (existe deja)...");
            MyZoo.addAnimal(elephant); // Affiche "l'animal existe deja !!"
        } catch (ZooFullException e) {
            System.err.println(e.getMessage());
        }
       */
        //ajouter tout les animaux au zoo
        MyZoo.addAnimal(lion);
        MyZoo.addAnimal(elephant);
        MyZoo.addAnimal(zebra);
        MyZoo.addAnimal(parrot);




        System.out.println("****** lutilisation de displayZoo() *******");
        MyZoo.displayZoo();

        System.out.println("****** lutilisation de system.out.println(MyZoo) *******");
        System.out.println(MyZoo); //affichage de zoo sans tostring

        System.out.println("****** lutilisation de tostring de zoo  *******");
        System.out.println(MyZoo.toString()); //affichage de zoo avec tostring

      System.out.println("Ajout de lion : "+ MyZoo.addAnimal(lion));
      System.out.println("Ajout de elephant : "+ MyZoo.addAnimal(elephant));
      System.out.println("Ajout de zebra : "+ MyZoo.addAnimal(zebra));
      System.out.println("Ajout de parrot : "+ MyZoo.addAnimal(parrot));

      System.out.println("Animaux dans le zoo :");
      for (int i=0; i<MyZoo.getanimalCount(); i++) {
        System.out.println(MyZoo.getanimals()[i].getname()); // retourne lindice de lanimal rechercher
      }
      System.out.println( "Suppression de elephant : " + MyZoo.removeAnimal(elephant));

      System.out.println("Animaux après suppression :");
      for (int i=0; i<MyZoo.getanimalCount(); i++) {
        System.out.println(MyZoo.getanimals()[i].getname());
      }
      System.out.println( "Le zoo est-il plein ? " + MyZoo.isZooFull());


        System.out.println("****** lutilisation de tostring de l'animal *******"); //laffichage correcte des animaux
        System.out.println(lion.toString());

      System.out.println("Zoo avec le plus d'animaux : " + Zoo.comparerZoo(MyZoo,MyZoo2));

      AnimalAquatique a1 = new AnimalAquatique("mm","loulou",7,true , "sea");
      AnimalDauphin d1 = new AnimalDauphin("ll","aa",8,true,"amazon",33);
      AnimalPenguin p1 = new AnimalPenguin("ll","aa",8,true,"amazon",31);

      System.out.println(a1.toString());
      System.out.println(d1.toString());
      System.out.println(p1.toString());

      a1.swim();
      d1.swim();
      p1.swim();





    }

}