public class Rabbit extends AbstractAnimal {
    public Rabbit(int id, int inventoryNumber, String name) {
        super(id, inventoryNumber, name);
    }

    @Override
    public String speak() {
        return "...(тишина)...";
    }

    @Override
    public String toString() {
        return "Кролик " + name + " (Инв. №: " + inventoryNumber + ")";
    }
}