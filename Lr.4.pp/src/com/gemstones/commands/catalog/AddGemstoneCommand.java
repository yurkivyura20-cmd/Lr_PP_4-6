package com.gemstones.commands.catalog;

import com.gemstones.commands.Command;
import com.gemstones.model.*;
import java.util.Scanner;

public class AddGemstoneCommand implements Command {

    private final Scanner scanner;
    private final GemstonesCatalog catalog;

    public AddGemstoneCommand(Scanner scanner, GemstonesCatalog catalog) {
        this.scanner = scanner;
        this.catalog = catalog;
    }

    @Override
    public String getKey() {
        return "add";
    }

    @Override
    public String getDescription() {
        return "Додати новий камінь до каталогу";
    }

    @Override
    public void execute(String[] args) {
        System.out.println("\n╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║              ДОДАВАННЯ НОВОГО КАМЕНЯ                      ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");

        try {
            System.out.print("\nВиберіть категорію:\n1. Дорогоцінний\n2. Напівкоштовний\n3. Виробний\nВаш вибір: ");
            int categoryChoice = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Назва каменя: ");
            String name = scanner.nextLine().trim();

            System.out.print("Вага (карати): ");
            double weight = Double.parseDouble(scanner.nextLine().trim());

            System.out.print("Прозорість (0-100%): ");
            double transparency = Double.parseDouble(scanner.nextLine().trim());

            System.out.print("Колір: ");
            String color = scanner.nextLine().trim();

            System.out.print("Чистота: ");
            String clarity = scanner.nextLine().trim();

            System.out.print("Ціна за карат ($): ");
            double pricePerCarat = Double.parseDouble(scanner.nextLine().trim());

            System.out.print("Походження: ");
            String origin = scanner.nextLine().trim();

            System.out.print("Опис: ");
            String description = scanner.nextLine().trim();

            Gemstone gemstone = null;

            switch (categoryChoice) {
                case 1:
                    System.out.print("Тип огранювання: ");
                    String cut = scanner.nextLine().trim();
                    gemstone = new PreciousGemstone(name, weight, transparency, color,
                            clarity, pricePerCarat, origin, description, cut);
                    break;

                case 2:
                    System.out.print("Твердість (1-10 за Моосом): ");
                    double hardness = Double.parseDouble(scanner.nextLine().trim());
                    gemstone = new SemiPreciousGemstone(name, weight, transparency, color,
                            clarity, pricePerCarat, origin, description, hardness);
                    break;

                case 3:
                    System.out.print("Візерунок/текстура: ");
                    String pattern = scanner.nextLine().trim();
                    gemstone = new OrnamentalGemstone(name, weight, transparency, color,
                            clarity, pricePerCarat, origin, description, pattern);
                    break;

                default:
                    System.out.println("✗ Невірний вибір категорії!");
                    return;
            }

            catalog.addGemstone(gemstone);
            System.out.println("\n✓ Камінь успішно додано до каталогу!");
            System.out.println("  ID каменя: " + gemstone.getGemstoneId());

        } catch (NumberFormatException e) {
            System.out.println("✗ Помилка: Невірний формат числа!");
        } catch (Exception e) {
            System.out.println("✗ Помилка: " + e.getMessage());
        }
    }
}