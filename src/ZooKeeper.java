public class ZooKeeper {
    private String name;
    private String speciality;

    public ZooKeeper(String name, String speciality) {
        this.name = name;
        this.speciality = speciality;
    }

    public void feedAnimal(Animal a) {
        System.out.println("Animal " + a + " has been fed.");
    }

    @Override
    public String toString() {
        return "ZooKeeper{" +
                "name='" + name + '\'' +
                ", speciality='" + speciality + '\'' +
                '}';
    }
}
