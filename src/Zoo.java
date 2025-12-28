import java.util.ArrayList;
import java.util.List;

public class Zoo {
    private final Clinic clinic;
    private final List<AbstractAnimal> animals;
    private final List<InventoryItem> inventory;

    public Zoo(Clinic clinic) {
        this.clinic = clinic;
        this.animals = new ArrayList<>();
        this.inventory = new ArrayList<>();
    }

    public boolean addAnimal(AbstractAnimal animal) {
        if (clinic.checkHealth(animal)) {
            animals.add(animal);
            inventory.add(animal); 
            System.out.println(animal.getName() + " принят в зоопарк.");
            return true;
        } else {
            System.out.println(animal.getName() + " отклонен из-за проблем со здоровьем.");
            return false;
        }
    }

    public void addInventoryItem(InventoryItem item) {
        inventory.add(item);
        System.out.println("На баланс поставлено: " + item.getClass().getSimpleName());
    }

    public void feedAnimals() {
        System.out.println("\n--- Время кормления ---");
        for (AbstractAnimal animal : animals) {
            animal.eat(5);
            System.out.println(animal.getName() + " накормлен. Уровень счастья повышен.");
        }
    }

    public void printInventoryReport() {
        System.out.println("\n--- Отчет по инвентарю ---");
        for (InventoryItem item : inventory) {
            System.out.println(item.toString());
        }
        System.out.println("Всего объектов: " + inventory.size());
    }

    public void printAnimalsSound() {
        System.out.println("\n--- Звуки зоопарка ---");
        for (AbstractAnimal animal : animals) {
            System.out.println(animal.getName() + ": " + animal.speak());
        }
    }
}