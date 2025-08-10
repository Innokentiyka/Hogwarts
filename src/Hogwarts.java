public abstract class Hogwarts {
    private String name;
    private int magic;
    private int teleport;

    public Hogwarts(String name,int teleport, int magic) {
        this.teleport = teleport;
        this.magic = magic;
        this.name = name;
    }

    public int getMagic() {
        return magic;
    }

    public void setMagic(int magic) {
        this.magic = magic;
    }

    public int getTeleport() {
        return teleport;
    }

    public void setTeleport(int teleport) {
        this.teleport = teleport;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    protected abstract String House();


    public void printDescription() {
        System.out.println("— — —");
        System.out.println("Студент: " + name);
        System.out.println("Сила магии: " + magic + " | Расстояние трансгрессии: " + teleport);
        System.out.println(House());
    }

    public static void compare (Hogwarts a, Hogwarts b){
        System.out.println("— — —");
        System.out.println(a.getName() + " vs " + b.getName());

        if (a.getMagic() > b.getMagic()){
            System.out.println("У " + a.getName() + " больше магия, чем у " + b.getName());
        } else if (b.getMagic() > a.getMagic()) {
            System.out.println("У " + b.getName() + " больше магия, чем у " + a.getName());
        }else {
            System.out.println("У них одинаковая магия");
        }

        if (a.getTeleport() > b.getTeleport()){
            System.out.println("У " + a.getName() + " больше трансгрессия, чем у " + b.getName());
        } else if (b.getTeleport() > a.getTeleport()) {
            System.out.println("У " + b.getName() + " больше трансгрессия, чем у " + a.getName());
        }else {
            System.out.println("У них одинаковая трансгрессия");
        }


    }




}
