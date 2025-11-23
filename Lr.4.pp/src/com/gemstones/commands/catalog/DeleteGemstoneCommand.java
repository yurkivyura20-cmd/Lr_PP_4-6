package com.gemstones.commands.catalog;

import com.gemstones.commands.Command;
import com.gemstones.model.GemstonesCatalog;
import java.util.Scanner;

public class DeleteGemstoneCommand implements Command {

    private final Scanner scanner;
    private final GemstonesCatalog catalog;

    public DeleteGemstoneCommand(Scanner scanner, GemstonesCatalog catalog) {
        this.scanner = scanner;
        this.catalog = catalog;
    }

    @Override
    public String getKey() {
        return "delete";
    }

    @Override
    public String getDescription() {
        return "Видалити камінь з каталогу";
    }

    @Override
    public void execute(String[] args) {
        System.out.println("\n=== Видалення каменя ===");

        if (catalog.getSize() == 0) {
            System.out.println("✗ Каталог порожній!");
            return;
        }

        catalog.printCatalog();

        try {
            System.out.print("\nВведіть ID каменя для видалення: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            if (catalog.removeGemstone(id)) {
                System.out.println("✓ Камінь успішно видалено!");
            } else {
                System.out.println("✗ Камінь з таким ID не знайдено!");
            }
        } catch (NumberFormatException e) {
            System.out.println("✗ Помилка: Невірний формат ID!");
        }
    }
}