import java.util.Random;

public class VeterinaryClinic implements Clinic {
    @Override
    public boolean checkHealth(AnimalInterface animal) {
        System.out.println("Проверка здоровья животного ID: " + animal.getId());
        Random random = new Random();
        boolean isHealthy = random.nextBoolean();
        
        if (isHealthy) {
            System.out.println("Здоровье в порядке. Допущен.");
            animal.setHealthy(true);
            return true;
        } else {
            System.out.println("Проблемы со здоровьем. Требуется лечение.");
            animal.setHealthy(false);
            return false;
        }
    }
}