import java.util.Objects;

public class Prop {

    //Atributs

    private String propID;
    private String adress;
    private String city;
    private float price;

    //Constructors;

    Prop(String propID, String adress, String city, float price){
        this.propID= propID;
        this.adress= adress;
        this.city= city;
        this.price= price;

    }

    //Setter

    public void setPropID(String propID) {
        this.propID = propID;
    }

    public void setAdress(String adress) {
        this.adress = adress;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    // Getter

    public String getPropID() {
        return propID;
    }

    public String getAdress() {
        return adress;
    }

    public String getCity() {
        return city;
    }

    public float getPrice() {
        return price;
    }

    //Altres métodes

    public boolean isCheaperThan(Prop p){
        return this.getPrice() <  p.getPrice();
    }

    public boolean sameCity(Prop p){
        return this.getCity().equals(p.getCity());
    }

}
