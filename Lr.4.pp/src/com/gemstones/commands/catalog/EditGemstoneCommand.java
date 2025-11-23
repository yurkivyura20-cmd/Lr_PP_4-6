package com.gemstones.commands.catalog;

import com.gemstones.commands.Command;
import com.gemstones.model.*;
import java.util.Scanner;

public class EditGemstoneCommand implements Command {

    private final Scanner scanner;
    private final GemstonesCatalog catalog;

    public EditGemstoneCommand(Scanner scanner, GemstonesCatalog catalog) {
        this.scanner = scanner;
        this.catalog = catalog;
    }

    @Override
    public String getKey() {
        return "edit";
    }

    @Override
    public String getDescription() {
        return "Редагувати існуючий камінь";
    }

    @Override
    public void execute(String[] args) {
        System.out.println("\n=== Редагування каменя ===");

        if (catalog.getSize() == 0) {
            System.out.println("✗ Каталог порожній!");
            return;
        }

        catalog.printCatalog();

        try {
            System.out.print("\nВведіть ID каменя для редагування: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            Gemstone gemstone = catalog.findById(id);
            if (gemstone == null) {
                System.out.println("✗ Камінь з таким ID не знайдено!");
                return;
            }

            System.out.println("\nПоточна інформація:");
            gemstone.printInfo();

            System.out.println("\nЩо ви хочете змінити?");
            System.out.println("1. Назву");
            System.out.println("2. Вагу");
            System.out.println("3. Прозорість");
            System.out.println("4. Ціну за карат");
            System.out.print("Ваш вибір: ");

            int choice = Integer.parseInt(scanner.nextLine().trim());

            switch (choice) {
                case 1:
                    System.out.print("Нова назва: ");
                    gemstone.setName(scanner.nextLine().trim());
                    break;
                case 2:
                    System.out.print("Нова вага (карати): ");
                    gemstone.setWeight(Double.parseDouble(scanner.nextLine().trim()));
                    break;
                case 3:
                    System.out.print("Нова прозорість (0-100%): ");
                    gemstone.setTransparency(Double.parseDouble(scanner.nextLine().trim()));
                    break;
                case 4:
                    System.out.print("Нова ціна за карат ($): ");
                    gemstone.setPricePerCarat(Double.parseDouble(scanner.nextLine().trim()));
                    break;
                default:
                    System.out.println("✗ Невірний вибір!");
                    return;
            }

            System.out.println("✓ Камінь успішно оновлено!");

        } catch (NumberFormatException e) {
            System.out.println("✗ Помилка: Невірний формат даних!");
        }
    }
}