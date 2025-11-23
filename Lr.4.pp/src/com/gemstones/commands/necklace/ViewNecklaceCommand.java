package com.gemstones.commands.necklace;

import com.gemstones.commands.Command;
import com.gemstones.model.Necklace;
import com.gemstones.model.NecklaceManager;
import java.util.Scanner;

public class ViewNecklaceCommand implements Command {

    private final Scanner scanner;
    private final NecklaceManager manager;

    public ViewNecklaceCommand(Scanner scanner, NecklaceManager manager) {
        this.scanner = scanner;
        this.manager = manager;
    }

    @Override
    public String getKey() {
        return "view";
    }

    @Override
    public String getDescription() {
        return "Переглянути інформацію про намисто";
    }

    @Override
    public void execute(String[] args) {
        if (manager.getAllNecklaces().isEmpty()) {
            System.out.println("\n✗ Немає створених намист!");
            return;
        }

        manager.printAllNecklaces();

        System.out.print("\nВведіть ID намиста для детального перегляду (або 0 для виходу): ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());

            if (id == 0) return;

            Necklace necklace = manager.findById(id);
            if (necklace == null) {
                System.out.println("✗ Намисто з таким ID не знайдено!");
                return;
            }

            necklace.printNecklaceInfo();

        } catch (NumberFormatException e) {
            System.out.println("✗ Помилка: Невірний формат ID!");
        }
    }
}