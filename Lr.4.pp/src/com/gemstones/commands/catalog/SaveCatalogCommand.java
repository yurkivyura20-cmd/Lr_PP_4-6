package com.gemstones.commands.catalog;

import com.gemstones.commands.Command;
import com.gemstones.model.GemstonesCatalog;
import java.util.Scanner;

//Команда для збереження каталогу у файл
public class SaveCatalogCommand implements Command {

    private final Scanner scanner;
    private final GemstonesCatalog catalog;

    //Конструктор ініціалізує команду
    public SaveCatalogCommand(Scanner scanner, GemstonesCatalog catalog) {
        this.scanner = scanner;
        this.catalog = catalog;
    }

    @Override
    public String getKey() {
        return "save";
    }

    @Override
    public String getDescription() {
        return "Зберегти каталог у файл";
    }

    @Override
    public void execute(String[] args) {
        System.out.println("\n=== Збереження каталогу ===");

        System.out.print("Введіть ім'я файлу (натисніть Enter для 'catalog.dat'): ");
        String filename = scanner.nextLine().trim();

        if (filename.isEmpty()) {
            filename = "catalog.dat";
        }

        try {
            catalog.saveToFile(filename);
        } catch (Exception e) {
            System.out.println("✗ Помилка збереження: " + e.getMessage());
        }
    }
}