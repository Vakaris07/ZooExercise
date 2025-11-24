import java.util.ArrayList;

public class Enclosure {
    private String name;
    private String habitatType;
    private ArrayList<Animal> animals;

    public Enclosure(String name, String habitatType) {
        this.animals = new ArrayList<Animal>();
        this.habitatType = habitatType;
        this.name = name;
    }

    public void addAnimal(Animal a) {
        animals.add(a);
    }

    public void removeAnimal(Animal a) {
        for (int i = 0; i < animals.size(); i++) {
            if (animals.get(i).equals(a)) {
                animals.remove(i);
            }
        }
    }

    public ArrayList<Animal> listAnimals() {
        return animals;
    }

    @Override
    public String toString() {
        return "Enclosure{" +
                "name='" + name + '\'' +
                ", habitatType='" + habitatType + '\'' +
                ", animals=" + animals +
                '}';
    }
}
