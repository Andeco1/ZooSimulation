public class Monkey extends AbstractAnimal {
    public Monkey(int id, int inventoryNumber, String name) {
        super(id, inventoryNumber, name);
    }

    @Override
    public String speak() {
        return "Уу-уу-аа-аа!";
    }

    @Override
    public String toString() {
        return "Обезьяна " + name + " (Инв. №: " + inventoryNumber + ")";
    }
}