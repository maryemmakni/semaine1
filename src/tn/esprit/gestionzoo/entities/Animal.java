package tn.esprit.gestionzoo.entities;

public class Animal {
    protected String family , name ;
    protected int age  ;
    protected boolean isMammal;




    public Animal(String family , String name , int age , boolean isMammal)// constructeur parametré
    {
        this.family=family;
        this.name=name;
        if(age<0)
        {
            this.age = 0;//fixe lage a 0 si une valeur negatif est donée
            System.out.println("attention : age negatif " + name +" , age initalisé a 0 ");
        }
        else {
            this.age = age;
        }
        this.isMammal=isMammal;

    }
    public String getfamily()
    {return family ; }
    public String getname()
    {return name; }
    public int getage()
    {return age ;}

    //setters
    public void setFamily(String family)
    {this.family=family; }
    public void setname(String name)
    {this.name=name; }
    public void setage(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Invalid Age");
        }
    }

    public void setisMammal(boolean isMammal)
        {this.isMammal=isMammal; }


    @Override
    public String toString() {
        return "Animal{" +
                "family='" + family + '\'' +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", isMammal=" + isMammal +
                '}';
    }



}