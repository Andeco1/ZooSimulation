public class Tiger extends AbstractAnimal {
    public Tiger(int id, int inventoryNumber, String name) {
        super(id, inventoryNumber, name);
    }

    @Override
    public String speak() {
        return "Рррр-аргх!";
    }

    @Override
    public String toString() {
        return "Тигр " + name + " (Инв. №: " + inventoryNumber + ")";
    }
}