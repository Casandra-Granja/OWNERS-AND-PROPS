public class Boat extends Prop{

    //Atributs

    private float length;
    private boolean navigable;

    //Constructor

    public Boat(String propID, String adress, String city, float price, float length, boolean navigable){
        super(propID, adress, city, price);
        this.length=length;
        this.navigable= navigable;
    }

    //Setter

    public void setlength(float length){
        this.length= length;
    }

    public void setNavigable(boolean navigable){
        this.navigable= navigable;
    }

    //Getter

    public float getLength(){
        return length;
    }

    public boolean getNavigable(){
        return navigable;
    }
}
