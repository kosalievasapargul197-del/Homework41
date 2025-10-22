//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

     Programmer programmer = new Programmer("Амир","Програмист","PeakSoft");
        System.out.println("==== програмист ====");
        System.out.println(programmer);
        programmer.programing();
        programmer.learn();
        programmer.walk();
        programmer.eat();

        Dancer dancer = new Dancer("Асем", "Танцовщица", "New Jeans");
        System.out.println("==== Танцор ====");
        System.out.println(dancer);
        dancer.dancer();
        dancer.learn();
        dancer.walk();
        dancer.eat();

        Singer singer = new Singer("Альбина", "Музыкант", "Tokio Hotel");
        System.out.println("==== Певец ====");
        System.out.println(singer);
        singer.singing();
        singer.playGuitar();
        singer.learn();
        singer.walk();
        singer.eat();


    }
}