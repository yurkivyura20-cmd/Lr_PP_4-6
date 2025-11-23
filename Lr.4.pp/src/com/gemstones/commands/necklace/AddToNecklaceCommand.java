package com.gemstones.commands.necklace;

import com.gemstones.commands.Command;
import com.gemstones.model.*;
import java.util.Scanner;

public class AddToNecklaceCommand implements Command {

    private final Scanner scanner;
    private final NecklaceManager manager;

    public AddToNecklaceCommand(Scanner scanner, NecklaceManager manager) {
        this.scanner = scanner;
        this.manager = manager;
    }

    @Override
    public String getKey() {
        return "add_stone";
    }

    @Override
    public String getDescription() {
        return "Додати камінь до намиста";
    }

    @Override
    public void execute(String[] args) {
        System.out.println("\n=== Додавання каменя до намиста ===");

        if (manager.getAllNecklaces().isEmpty()) {
            System.out.println("✗ Немає створених намист! Спочатку створіть намисто.");
            return;
        }

        if (manager.getCatalog().getSize() == 0) {
            System.out.println("✗ Каталог каменів порожній! Спочатку додайте камені до каталогу.");
            return;
        }

        manager.printAllNecklaces();

        try {
            System.out.print("\nВведіть ID намиста: ");
            int necklaceId = Integer.parseInt(scanner.nextLine().trim());

            Necklace necklace = manager.findById(necklaceId);
            if (necklace == null) {
                System.out.println("✗ Намисто з таким ID не знайдено!");
                return;
            }

            System.out.println("\nДоступні камені в каталозі:");
            manager.getCatalog().printCatalog();

            System.out.print("\nВведіть ID каменя: ");
            int gemstoneId = Integer.parseInt(scanner.nextLine().trim());

            Gemstone gemstone = manager.getCatalog().findById(gemstoneId);
            if (gemstone == null) {
                System.out.println("✗ Камінь з таким ID не знайдено!");
                return;
            }

            necklace.addGemstone(gemstone);
            System.out.println("✓ Камінь '" + gemstone.getName() + "' додано до намиста!");

        } catch (NumberFormatException e) {
            System.out.println("✗ Помилка: Невірний формат ID!");
        }
    }
}
