package com.gemstones.commands.necklace;

import com.gemstones.commands.Command;
import com.gemstones.model.Gemstone;
import com.gemstones.model.Necklace;
import com.gemstones.model.NecklaceManager;
import java.util.List;
import java.util.Scanner;

public class FindByTransparencyCommand implements Command {

    private final Scanner scanner;
    private final NecklaceManager manager;

    public FindByTransparencyCommand(Scanner scanner, NecklaceManager manager) {
        this.scanner = scanner;
        this.manager = manager;
    }

    @Override
    public String getKey() {
        return "find_transparency";
    }

    @Override
    public String getDescription() {
        return "Знайти камені за діапазоном прозорості";
    }

    @Override
    public void execute(String[] args) {
        System.out.println("\n=== Пошук за прозорістю ===");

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

            System.out.print("Мінімальна прозорість (%): ");
            double min = Double.parseDouble(scanner.nextLine().trim());

            System.out.print("Максимальна прозорість (%): ");
            double max = Double.parseDouble(scanner.nextLine().trim());

            List<Gemstone> found = necklace.findByTransparency(min, max);

            if (found.isEmpty()) {
                System.out.println("\n✗ Камені з прозорістю в діапазоні " + min + "-" + max + "% не знайдено!");
            } else {
                System.out.println("\n✓ Знайдено каменів: " + found.size());
                System.out.println("Діапазон прозорості: " + min + "-" + max + "%\n");

                for (Gemstone g : found) {
                    System.out.printf("ID: %-3d | %-20s | Прозорість: %5.1f%% | Вага: %6.2f карат | $%-8.2f%n",
                            g.getGemstoneId(), g.getName(), g.getTransparency(),
                            g.getWeight(), g.calculateTotalPrice());
                }
            }

        } catch (NumberFormatException e) {
            System.out.println("✗ Помилка: Невірний формат даних!");
        }
    }
}