import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Clinic vetClinic = new VeterinaryClinic();
        Zoo moscowZoo = new Zoo(vetClinic);
        
        Scanner scanner = new Scanner(System.in);
        int idCounter = 1;
        int invCounter = 1000;
        boolean isRunning = true;

        System.out.println("Добро пожаловать в ERP Московского Зоопарка");

        while (isRunning) {
            System.out.println("\nВыберите операцию:");
            System.out.println("1. Принять новое животное");
            System.out.println("2. Добавить инвентарь (Стол/ПК)");
            System.out.println("3. Накормить всех животных");
            System.out.println("4. Отчет: Инвентаризация");
            System.out.println("5. Отчет: Голоса животных");
            System.out.println("6. Выход");
            System.out.print("> ");

            String input = scanner.nextLine();

            switch (input) {
                case "1":
                    System.out.println("Выберите вид (1: Тигр, 2: Обезьяна, 3: Кролик):");
                    String type = scanner.nextLine();
                    System.out.println("Имя:");
                    String name = scanner.nextLine();
                    
                    AbstractAnimal newAnimal = null;
                    if (type.equals("1")) newAnimal = new Tiger(idCounter++, invCounter++, name);
                    else if (type.equals("2")) newAnimal = new Monkey(idCounter++, invCounter++, name);
                    else if (type.equals("3")) newAnimal = new Rabbit(idCounter++, invCounter++, name);
                    
                    if (newAnimal != null) {
                        moscowZoo.addAnimal(newAnimal);
                    } else {
                        System.out.println("Неизвестный вид животного.");
                    }
                    break;
                
                case "2":
                    System.out.println("Тип (1: Стол, 2: Компьютер):");
                    String invType = scanner.nextLine();
                    if (invType.equals("1")) {
                        moscowZoo.addInventoryItem(new Table(invCounter++));
                    } else if (invType.equals("2")) {
                        moscowZoo.addInventoryItem(new Computer(invCounter++));
                    }
                    break;

                case "3":
                    moscowZoo.feedAnimals();
                    break;

                case "4":
                    moscowZoo.printInventoryReport();
                    break;
                    
                case "5":
                    moscowZoo.printAnimalsSound();
                    break;

                case "6":
                    isRunning = false;
                    break;

                default:
                    System.out.println("Неверная команда.");
            }
        }
        scanner.close();
    }
}