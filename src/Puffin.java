public class Puffin extends Hogwarts{
    private int hardWorking;
    private int loyal;
    private int honest;

    public Puffin(String name, int teleport, int magic, int hardWorking, int loyal, int honest) {
        super(name, teleport, magic);
        this.hardWorking = hardWorking;
        this.loyal = loyal;
        this.honest = honest;
    }

    public int getHardWorking() {
        return hardWorking;
    }

    public void setHardWorking(int hardWorking) {
        this.hardWorking = hardWorking;
    }

    public int getLoyal() {
        return loyal;
    }

    public void setLoyal(int loyal) {
        this.loyal = loyal;
    }

    public int getHonest() {
        return honest;
    }

    public void setHonest(int honest) {
        this.honest = honest;
    }

    @Override
    protected String House (){
        return "|трудолюбие: " + hardWorking + " |верность: " + loyal + " |честность: " + honest;
    };

    public int sum(){
        return hardWorking+loyal+honest;
    };

    public static void compasionPuffin(Puffin a, Puffin b){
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
