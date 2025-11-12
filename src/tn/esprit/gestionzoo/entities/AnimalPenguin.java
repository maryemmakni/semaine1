package tn.esprit.gestionzoo.entities;

public class AnimalPenguin extends AnimalAquatique{
    private float swimmingdepth;

    public AnimalPenguin(String family , String name , int age , boolean isMammal , String habitat , float swimmingDepth) {
        super(family , name , age , isMammal , habitat);
        this.swimmingdepth = swimmingDepth;
    }
    public float getSwimmingdepth() {
        return swimmingdepth;
    }
    public void setSwimmingdepth(float swimmingdepth) {
        this.swimmingdepth = swimmingdepth;
    }

    @Override
    public String toString(){
        return super.toString()+" ,swimmingDepth="+swimmingdepth;
    }

}


