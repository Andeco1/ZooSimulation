public class Table implements InventoryItem {
    private int number;

    public Table(int number) {
        this.number = number;
    }

    @Override
    public int getNumber() {
        return number;
    }

    @Override
    public String toString() {
        return "Стол №" + number;
    }
}