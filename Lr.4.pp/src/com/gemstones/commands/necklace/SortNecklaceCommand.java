package com.gemstones.commands.necklace;

import com.gemstones.commands.Command;
import com.gemstones.model.Necklace;
import com.gemstones.model.NecklaceManager;
import java.util.Scanner;

public class SortNecklaceCommand implements Command {

    private final Scanner scanner;
    private final NecklaceManager manager;

    public SortNecklaceCommand(Scanner scanner, NecklaceManager manager) {
        this.scanner = scanner;
        this.manager = manager;
    }

    @Override
    public String getKey() {
        return "sort";
    }

    @Override
    public String getDescription() {
        return "Відсортувати камені в намисті";
    }

    @Override
    public void execute(String[] args) {
        System.out.println("\n=== Сортування каменів ===");

        if (manager.getAllNecklaces().isEmpty()) {
            System.out.println("✗ Немає створених намист!");
            return;
        }

        manager.printAllNecklaces();

        try {
            System.out.print("\nВведіть ID намиста: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            Necklace necklace = manager.findById(id);
            if (necklace == null) {
                System.out.println("✗ Намисто з таким ID не знайдено!");
                return;
            }

            System.out.println("\nВиберіть критерій сортування:");
            System.out.println("1. За вартістю (від дорожчих)");
            System.out.println("2. За вагою (від важчих)");
            System.out.println("3. За прозорістю (від прозоріших)");
            System.out.println("4. За назвою (алфавітно)");
            System.out.print("Ваш вибір: ");

            int choice = Integer.parseInt(scanner.nextLine().trim());

            switch (choice) {
                case 1:
                    necklace.sortByPrice();
                    System.out.println("✓ Камені відсортовано за вартістю!");
                    break;
                case 2:
                    necklace.sortByWeight();
                    System.out.println("✓ Камені відсортовано за вагою!");
                    break;
                case 3:
                    necklace.sortByTransparency();
                    System.out.println("✓ Камені відсортовано за прозорістю!");
                    break;
                case 4:
                    necklace.sortByName();
                    System.out.println("✓ Камені відсортовано за назвою!");
                    break;
                default:
                    System.out.println("✗ Невірний вибір!");
                    return;
            }

            necklace.printNecklaceInfo();

        } catch (NumberFormatException e) {
            System.out.println("✗ Помилка: Невірний формат даних!");
        }
    }
}