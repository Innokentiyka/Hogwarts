public class  Grifindor extends Hogwarts  {
    private int nobility;
    private int honor;
    private int bravery;


    public Grifindor(String name,int teleport, int magic, int nobility, int honor, int bravery) {
        super(name,magic,teleport);
        this.nobility = nobility;
        this.honor = honor;
        this.bravery = bravery;
    }


    public int getNobility() {
        return nobility;
    }

    public int getHonor() {
        return honor;
    }

    public int getBravery() {
        return bravery;
    }


    public void setNobility(int nobility) {
        this.nobility = nobility;
    }

    public void setHonor(int honor) {
        this.honor = honor;
    }

    public void setBravery(int bravery) {
        this.bravery = bravery;
    }
    @Override
    protected String House (){
        return "|благородство: " + nobility + " |честь: " + honor + " |храбрость: " + bravery;
    };


    public int sum(){
        return nobility+honor+bravery;
    };

    public static void compasionGrifindor(Grifindor a, Grifindor b){
        System.out.println(a.getName()+ " vs " + b.getName() );
        if (a.sum() > b.sum()){
            System.out.println("Победил " + a.getName() + " Кол-во очков: " + a.sum());
        }else if(b.sum() > a.sum()) {
            System.out.println("Победил " + b.getName() + "Кол-во очков: " + b.sum());
        }else{
            System.out.println("Победила дружба(одинаковое количество очков)");
        }

    }


}
