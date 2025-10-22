public class Person {
    String name;
    String designation;



    public Person(String name, String designation){
        this.name = name;
        this.designation = designation;
    }

    public void learn (){
        System.out.println(name + ": " + "Учится");
    }
    public void walk(){
        System.out.println(name + ": " + "Ходит");
    } public void eat (){
        System.out.println(name + ": "+ "Ест" );
    }

    @Override
    public String toString() {
        return "\nname: " + name +
                "\ndesignation: " + designation;
    }
}
