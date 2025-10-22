public class Dancer extends Person {
    String groupName;

    public Dancer(String name, String designation, String groupName){
        super(name,designation);
        this.groupName = groupName;
    }
    public void dancer(){
        System.out.println(name+ ": " + "Танцует");
    }

    @Override
    public String toString() {
        return "Name: " + name +"\nDesignation: "+designation+
                "\nGroup name:" + groupName ;
    }
}
