package com.gemstones.commands.necklace;

import com.gemstones.commands.Command;
import com.gemstones.model.Necklace;
import com.gemstones.model.NecklaceManager;
import java.util.Scanner;

public class CalculateWeightCommand implements Command {

    private final Scanner scanner;
    private final NecklaceManager manager;

    public CalculateWeightCommand(Scanner scanner, NecklaceManager manager) {
        this.scanner = scanner;
        this.manager = manager;
    }

    @Override
    public String getKey() {
        return "weight";
    }

    @Override
    public String getDescription() {
        return "Підрахувати загальну вагу намиста";
    }

    @Override
    public void execute(String[] args) {
        System.out.println("\n=== Розрахунок ваги намиста ===");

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

            double totalWeight = necklace.getTotalWeight();
            System.out.println("\n╔═══════════════════════════════════════════════════════════╗");
            System.out.println("║ Намисто: " + necklace.getName());
            System.out.println("║ Кількість каменів: " + necklace.getGemstones().size());
            System.out.println("║ Загальна вага: " + String.format("%.2f", totalWeight) + " карат");
            System.out.println("║ Вага в грамах: " + String.format("%.2f", totalWeight * 0.2) + " г");
            System.out.println("╚═══════════════════════════════════════════════════════════╝");

        } catch (NumberFormatException e) {
            System.out.println("✗ Помилка: Невірний формат ID!");
        }
    }
}