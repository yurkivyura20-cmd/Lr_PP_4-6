package com.gemstones.commands.catalog;

import com.gemstones.commands.Command;
import com.gemstones.model.*;
import java.util.List;
import java.util.Scanner;

public class SearchGemstoneCommand implements Command {

    private final Scanner scanner;
    private final GemstonesCatalog catalog;

    public SearchGemstoneCommand(Scanner scanner, GemstonesCatalog catalog) {
        this.scanner = scanner;
        this.catalog = catalog;
    }

    @Override
    public String getKey() {
        return "search";
    }

    @Override
    public String getDescription() {
        return "Пошук каменів за параметрами";
    }

    @Override
    public void execute(String[] args) {
        System.out.println("\n=== Пошук каменів ===");
        System.out.println("1. Пошук за назвою");
        System.out.println("2. Фільтр за категорією");
        System.out.print("Ваш вибір: ");

        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());

            switch (choice) {
                case 1:
                    System.out.print("Введіть частину назви: ");
                    String name = scanner.nextLine().trim();
                    List<Gemstone> byName = catalog.searchByName(name);
                    displayResults(byName);
                    break;

                case 2:
                    System.out.println("Виберіть категорію:");
                    System.out.println("1. Дорогоцінні");
                    System.out.println("2. Напівкоштовні");
                    System.out.println("3. Виробні");
                    System.out.print("Ваш вибір: ");
                    int catChoice = Integer.parseInt(scanner.nextLine().trim());

                    GemstoneCategory category = null;
                    switch (catChoice) {
                        case 1: category = GemstoneCategory.PRECIOUS; break;
                        case 2: category = GemstoneCategory.SEMI_PRECIOUS; break;
                        case 3: category = GemstoneCategory.ORNAMENTAL; break;
                        default:
                            System.out.println("✗ Невірний вибір!");
                            return;
                    }

                    List<Gemstone> byCategory = catalog.filterByCategory(category);
                    displayResults(byCategory);
                    break;

                default:
                    System.out.println("✗ Невірний вибір!");
            }
        } catch (NumberFormatException e) {
            System.out.println("✗ Помилка: Невірний формат даних!");
        }
    }

    private void displayResults(List<Gemstone> results) {
        if (results.isEmpty()) {
            System.out.println("\n✗ Нічого не знайдено!");
            return;
        }

        System.out.println("\n✓ Знайдено каменів: " + results.size());
        for (Gemstone g : results) {
            System.out.printf("ID: %-3d | %-20s | %-15s | %6.2f карат | $%-8.2f%n",
                    g.getGemstoneId(), g.getName(), g.getCategoryName(),
                    g.getWeight(), g.calculateTotalPrice());
        }
    }
}
