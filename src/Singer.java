public class Singer extends Person {
    String bandName;

    public Singer(String name,String designation, String bandName){
        super(name,designation);
        this.bandName = bandName;
    }

      public void singing(){
          System.out.println(name + ": " + "Поёт");
      }
      public void playGuitar(){
          System.out.println(name + ": "+ "Играет на гитаре");
      }

    @Override
    public String toString() {
        return "Name: " + name + "\nDesignation: "+ designation+
                "\nBand name: " + bandName;
    }
}
