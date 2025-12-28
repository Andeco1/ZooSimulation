public class Computer implements InventoryItem {
    private int number;

    public Computer(int number) {
        this.number = number;
    }

    @Override
    public int getNumber() {
        return number;
    }

    @Override
    public String toString() {
        return "Компьютер №" + number;
    }
}