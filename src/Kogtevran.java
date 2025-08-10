public class Kogtevran extends Hogwarts {
    private int intelligent;
    private int wise;
    private int witty;
    private int creativity;

    public Kogtevran(String name, int teleport, int magic, int intelligent, int wise, int witty, int creativity) {
        super(name, teleport, magic);
        this.intelligent = intelligent;
        this.wise = wise;
        this.witty = witty;
        this.creativity = creativity;
    }

    public int getIntelligent() {
        return intelligent;
    }

    public void setIntelligent(int intelligent) {
        this.intelligent = intelligent;
    }

    public int getWise() {
        return wise;
    }

    public void setWise(int wise) {
        this.wise = wise;
    }

    public int getWitty() {
        return witty;
    }

    public void setWitty(int witty) {
        this.witty = witty;
    }

    public int getCreativity() {
        return creativity;
    }

    public void setCreativity(int creativity) {
        this.creativity = creativity;
    }

    @Override
    protected String House (){
        return "|ум: " + intelligent + " |мудрость: " + wise + " |остроумие: " + witty + " |творчество: " + creativity;
    };

    public int sum(){
        return intelligent+wise+witty+creativity;
    };

    public static void compasionKogtevran(Kogtevran a, Kogtevran b){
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
