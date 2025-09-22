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


    public String getName() {
        return name;
    }

    public String getAdress() {
        return adress;
    }

    public Prop[] getProps() {
        return props;
    }

    public int getNumProps() {
        return numProps;
    }

    public void setName(String name){
        this.name= name;
    }


    //Altres métodes

    public void addProp(Prop p){
        props[numProps]= p;
        numProps++;
    }

    public float cheapestPrice(){
        float min= props[1].getPrice();
        for(int i=0 ; i<numProps; i++ ){
            if( props[i].getPrice()< min){
                min = props[i].getPrice();
            }
        }

        return min;
    }

    public float expensivePrice(){
        float max= props[1].getPrice();
        for(int i=0 ; i<numProps; i++ ){
            if( props[i].getPrice()> max){
                max = props[i].getPrice();
            }
        }

        return max;
    }

    public float avaragePrice(){
        float sum= 0;
        for(int i=0; i<numProps;i++){
            sum= props[i].getPrice() + sum;
        }
                return sum/numProps;
    }

    public String cheapestProp(){
        float min= props[1].getPrice();
        String nomMin= "";
        for(int i=0; i<numProps; i++){
            if (props[i].getPrice()< min){
                min= props[i].getPrice();
                nomMin= props[i].getPropID();
            }
        }

        return  nomMin;
    }

    public void sort(){
        boolean sorted = false;
        while(!sorted){
            sorted = true;
            for(int i= 0; i< numProps-1; i++){
                if(props[i].getPrice()>props[i+1].getPrice()){
                    Prop temp= props[i]; //no posam get price per que volem ordenar-ho i dur tot el que hi ha dins sa prop, no només es preu.
                    props[i]= props[i+1];
                    props[i+1]= temp;
                    sorted = false;
                }
            }
        }
    }



}