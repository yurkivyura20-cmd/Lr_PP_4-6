package com.gemstones.commands.necklace;

import com.gemstones.commands.Command;
import com.gemstones.model.NecklaceManager;
import java.util.Scanner;

public class DeleteNecklaceCommand implements Command {

    private final Scanner scanner;
    private final NecklaceManager manager;

    public DeleteNecklaceCommand(Scanner scanner, NecklaceManager manager) {
        this.scanner = scanner;
        this.manager = manager;
    }

    @Override
    public String getKey() {
        return "delete";
    }

    @Override
    public String getDescription() {
        return "Видалити намисто";
    }

    @Override
    public void execute(String[] args) {
        System.out.println("\n=== Видалення намиста ===");

        if (manager.getAllNecklaces().isEmpty()) {
            System.out.println("✗ Немає створених намист!");
            return;
        }

        manager.printAllNecklaces();

        try {
            System.out.print("\nВведіть ID намиста для видалення: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            if (manager.deleteNecklace(id)) {
                System.out.println("✓ Намисто успішно видалено!");
            } else {
                System.out.println("✗ Намисто з таким ID не знайдено!");
            }
        } catch (NumberFormatException e) {
            System.out.println("✗ Помилка: Невірний формат ID!");
        }
    }
}