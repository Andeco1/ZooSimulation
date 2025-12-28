public abstract class AbstractAnimal implements AnimalInterface, InventoryItem {
    protected int id;
    protected int inventoryNumber;
    protected String name;
    protected boolean isHealthy;
    protected int foodLevel;

    public AbstractAnimal(int id, int inventoryNumber, String name) {
        this.id = id;
        this.inventoryNumber = inventoryNumber;
        this.name = name;
        this.isHealthy = true;
        this.foodLevel = 0;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public int getNumber() {
        return inventoryNumber;
    }

    @Override
    public boolean isHealthy() {
        return isHealthy;
    }

    @Override
    public void setHealthy(boolean healthy) {
        this.isHealthy = healthy;
    }

    public String getName() {
        return name;
    }

    public void eat(int foodAmount) {
        this.foodLevel += foodAmount;
    }

    public abstract String speak();
}