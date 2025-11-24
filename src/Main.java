//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Zoo zoo = new Zoo("Vilnius Zoo");
        ZooKeeper workerOne = new ZooKeeper("John","Mammal");
        ZooKeeper workerTwo = new ZooKeeper("Daenerys","Reptile");
        ZooKeeper workerThree = new ZooKeeper("Rhaenyra","Birds");
        Enclosure enclosureOne = new Enclosure("Mammals" , "Tundra environment");
        Enclosure enclosureTwo = new Enclosure("Birds", "Woods environment");
        Enclosure enclosureThree= new Enclosure("Reptite","Dry, warm environment");
        Mammal mammalOne = new Mammal("Dire Wolf",34, "Wolf",false);
        Mammal mammalTwo = new Mammal("White Fox", 9,"Fox",false);
        Reptile reptileOne = new Reptile("Drogon",15,"Dragon",false);
        Bird birdOne = new Bird("White Owl",3,"Owl",1.3);


        enclosureOne.addAnimal(mammalOne);
        enclosureOne.addAnimal(mammalTwo);
        enclosureTwo.addAnimal(birdOne);
        enclosureThree.addAnimal(reptileOne);

        zoo.addEnclosure(enclosureOne);
        zoo.addEnclosure(enclosureTwo);
        zoo.addEnclosure(enclosureThree);

        zoo.addKeeper(workerOne);
        zoo.addKeeper(workerTwo);
        zoo.addKeeper(workerThree);

        zoo.listAll();

        enclosureOne.removeAnimal(mammalTwo);

        zoo.listAll();

        mammalOne.makeSound();
        reptileOne.makeSound();
        birdOne.makeSound();

        workerTwo.feedAnimal(reptileOne);





    }
}