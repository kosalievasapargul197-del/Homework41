public class Programmer extends Person{
    String companyName;

    public Programmer(String name, String designation, String companyName){
        super(name,designation);
        this.companyName = companyName;
    }

    public void programing(){
        System.out.println(name +": "+ "Програмирует");
    }

    @Override
    public String toString() {
        return "Name: "+ name + "\nDesignation: " +
                designation + "\nCompany name:" + companyName;
    }
}
