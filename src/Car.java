public class Car {
    private String znacka;
    private String model;
    private int rokVyroby;
    private int rychlost;


    public Car(int rokVyroby, String model, String znacka) {
        this.rokVyroby = rokVyroby;
        this.model = model;
        this.znacka = znacka;
    }

    public void zrychli(int oKolik){
        for(int i = rychlost; i <= 10; i++){
            i = rychlost + 1;
        }

    }
    public void zpomal(int oKolik){
        for(int i = rychlost; i == 0; i++){
            i = rychlost - 1;
        }

    }
    public void zastav(){
        for(int i = rychlost; i == 0; i++){
            i = 0;
        }
    }
    public void vypisInfo(){
        System.out.println("znacka:" + getZnacka() + "model" + getModel() + "rok vyroby" + getRokVyroby());
    }

    @Override
    public String toString(){
        return "Auto{" +
                "znacka =" + znacka +
                "model =" + model +
                "rok vyroby =" + rokVyroby;
    }

    public int getRokVyroby(){
        return rokVyroby;
    }

    public String getZnacka(){
        return znacka;
    }

    public String getModel(){
        return model;
    }
}
