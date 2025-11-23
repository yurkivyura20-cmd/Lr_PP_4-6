package com.gemstones.commands.necklace;

import com.gemstones.commands.Command;
import com.gemstones.model.Necklace;
import com.gemstones.model.NecklaceManager;
import java.util.Scanner;

public class RemoveFromNecklaceCommand implements Command {

    private final Scanner scanner;
    private final NecklaceManager manager;

    public RemoveFromNecklaceCommand(Scanner scanner, NecklaceManager manager) {
        this.scanner = scanner;
        this.manager = manager;
    }

    @Override
    public String getKey() {
        return "remove_stone";
    }

    @Override
    public String getDescription() {
        return "Видалити камінь з намиста";
    }

    @Override
    public void execute(String[] args) {
        System.out.println("\n=== Видалення каменя з намиста ===");

        if (manager.getAllNecklaces().isEmpty()) {
            System.out.println("✗ Немає створених намист!");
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

            if (necklace.getGemstones().isEmpty()) {
                System.out.println("✗ Намисто порожнє!");
                return;
            }

            necklace.printNecklaceInfo();

            System.out.print("\nВведіть ID каменя для видалення: ");
            int gemstoneId = Integer.parseInt(scanner.nextLine().trim());

            if (necklace.removeGemstoneById(gemstoneId)) {
                System.out.println("✓ Камінь успішно видалено з намиста!");
            } else {
                System.out.println("✗ Камінь з таким ID не знайдено в цьому намисті!");
            }

        } catch (NumberFormatException e) {
            System.out.println("✗ Помилка: Невірний формат ID!");
        }
    }
}