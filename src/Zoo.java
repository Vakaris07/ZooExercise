import java.util.ArrayList;

public class Zoo {
    private String name;
    private ArrayList<Enclosure> enclosures;
    private ArrayList<ZooKeeper> keepers;

    public Zoo(String name) {
        this.name = name;
        this.enclosures = new ArrayList<Enclosure>();
        this.keepers = new ArrayList<ZooKeeper>();
    }

    public void addEnclosure(Enclosure e){
        enclosures.add(e);
    }
    public void addKeeper(ZooKeeper k){
        keepers.add(k);
    }
    public void listEnclosures(){
        for(int i=0; i<enclosures.size(); i++){
            System.out.println(enclosures.get(i));
        }
    }
    public void listAllAnimals(){
        for(int i=0; i<enclosures.size(); i++){
            System.out.println(enclosures.get(i).listAnimals());
        }
    }
    public void listAllKeepers(){
        for(int i=0; i<keepers.size(); i++){
            System.out.println(keepers.get(i));
        }
    }

    public void listAll(){
        listEnclosures();
        listAllAnimals();
        listAllKeepers();
        System.out.println();
    }
}
