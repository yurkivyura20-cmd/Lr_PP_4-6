package com.gemstones.commands.catalog;

import com.gemstones.commands.Command;
import com.gemstones.model.GemstonesCatalog;
import java.util.Scanner;

//Команда для завантаження каталогу з файлу.
public class LoadCatalogCommand implements Command {

    private final Scanner scanner;
    private final GemstonesCatalog catalog;

    //Конструктор ініціалізує команду
    public LoadCatalogCommand(Scanner scanner, GemstonesCatalog catalog) {
        this.scanner = scanner;
        this.catalog = catalog;
    }

    @Override
    public String getKey() {
        return "load";
    }

    @Override
    public String getDescription() {
        return "Завантажити каталог з файлу";
    }

    //Виконує завантаження каталогу
    @Override
    public void execute(String[] args) {
        System.out.println("\n=== Завантаження каталогу ===");

        System.out.print("Введіть ім'я файлу (натисніть Enter для 'catalog.dat'): ");
        String filename = scanner.nextLine().trim();

        if (filename.isEmpty()) {
            filename = "catalog.dat";
        }

        try {
            catalog.loadFromFile(filename);
        } catch (Exception e) {
            System.out.println("✗ Помилка завантаження: " + e.getMessage());
        }
    }
}