//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Grifindor garri = new Grifindor("Гарри Поттер",90, 80, 85, 75, 95);
        Grifindor germionа = new Grifindor("Гермиона Грейнджер",88, 70, 95, 90, 92);
        Grifindor ron = new Grifindor("Рон Уизли",75, 65, 70, 72, 78);

        Puffin zaxar = new Puffin("Захария Смит",66, 62, 60, 70, 65);
        Puffin serik = new Puffin("Седрик Диггори",85, 78, 82, 88, 80);
        Puffin jastin = new Puffin("Джастин Финч-Флетчли",72, 68, 70, 73, 69);

        Kogtevran cho = new Kogtevran("Чжоу Чанг", 80, 76, 85, 83, 79, 82);
        Kogtevran padma = new Kogtevran("Падма Патил", 78, 72, 84, 80, 81, 77);
        Kogtevran markus = new Kogtevran("Маркус Белби", 70, 66, 72, 74, 71, 69);

        Slytherin drako = new Slytherin("Драко Малфой", 82, 75, 80, 78, 85, 77, 88);
        Slytherin grek = new Slytherin("Грэхэм Монтегю", 68, 60, 60, 62, 70, 65, 64);
        Slytherin gregori = new Slytherin("Грегори Гойл", 60, 55, 58, 57, 59, 56, 54);

        garri.printDescription();
        drako.printDescription();

        Grifindor.compasionGrifindor(garri,germionа);

        Slytherin.compasionSlytherin(grek,gregori);

        Hogwarts.compare(garri,drako);
    }
}