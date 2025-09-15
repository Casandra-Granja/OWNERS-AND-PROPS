public class Owner {
    //Atributs

    public String name;
    public String adress;
    public Prop props[];
    public int numProps;

    //Constructor


    public Owner(String name, String adress, int numProps) {
        this.name = name;
        this.adress = adress;
        props= new Prop[5];
        this.numProps = numProps;
    }

    //Setter

    public void setName(String name){
        this.name= name;
    }


    public void addProp(Prop p){
        props[numProps]= p;
        numProps++;
    }
}