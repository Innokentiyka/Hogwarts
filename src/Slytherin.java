public class Slytherin extends Hogwarts{

    private int cunning;
    private int determination;
    private int ambition;
    private int resourcefulness;
    private int power;

    public Slytherin(String name, int teleport, int magic, int cunning, int determination, int ambition, int resourcefulness, int power) {
        super(name, teleport, magic);
        this.cunning = cunning;
        this.determination = determination;
        this.ambition = ambition;
        this.resourcefulness = resourcefulness;
        this.power = power;
    }

    public int getCunning() {
        return cunning;
    }

    public void setCunning(int cunning) {
        this.cunning = cunning;
    }

    public int getDetermination() {
        return determination;
    }

    public void setDetermination(int determination) {
        this.determination = determination;
    }

    public int getAmbition() {
        return ambition;
    }

    public void setAmbition(int ambition) {
        this.ambition = ambition;
    }

    public int getResourcefulness() {
        return resourcefulness;
    }

    public void setResourcefulness(int resourcefulness) {
        this.resourcefulness = resourcefulness;
    }

    public int getPower() {
        return power;
    }

    public void setPower(int power) {
        this.power = power;
    }

    @Override
    protected String House (){
        return "|хитрость: " + cunning + " |решительность: " + determination + " |амбициозность: " + ambition + " |находчивость: " + resourcefulness + " |сила: " + power;
    };

    public int sum(){
        return cunning+determination+ambition+resourcefulness+power;
    };

    public static void compasionSlytherin(Slytherin a, Slytherin b){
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
