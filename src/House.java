public class House extends Prop{

    //atributs

    private int numRooms;
    private boolean swimmingpool;

    //Constructor

    public House(String propID, String adress, String city, float price, int numRooms, boolean swimmingpool) {
        super(propID, adress, city, price);
        this.numRooms = numRooms;
        this.swimmingpool = swimmingpool;
    }

    //Setter

    public void setnumRooms( int numRooms){
        this.numRooms= numRooms;
    }

    public void setSwimmingpool(boolean swimmingpool){
        this.swimmingpool= swimmingpool;
    }

    //Getter

    public int getNumRooms(){
        return numRooms;
    }

    public boolean getswimmingpool(){
        return swimmingpool;
    }


}
