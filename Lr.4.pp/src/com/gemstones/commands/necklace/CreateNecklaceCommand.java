package com.gemstones.commands.necklace;

import com.gemstones.commands.Command;
import com.gemstones.model.Necklace;
import com.gemstones.model.NecklaceManager;
import java.util.Scanner;

//Команда для створення нового намиста
public class CreateNecklaceCommand implements Command {

    private final Scanner scanner;
    private final NecklaceManager manager;

    public CreateNecklaceCommand(Scanner scanner, NecklaceManager manager) {
        this.scanner = scanner;
        this.manager = manager;
    }

    @Override
    public String getKey() {
        return "create";
    }

    @Override
    public String getDescription() {
        return "Створити нове намисто";
    }

    @Override
    public void execute(String[] args) {
        System.out.println("\n╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║              СТВОРЕННЯ НОВОГО НАМИСТА                      ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");

        System.out.print("\nНазва намиста: ");
        String name = scanner.nextLine().trim();

        System.out.print("Опис: ");
        String description = scanner.nextLine().trim();

        Necklace necklace = manager.createNecklace(name, description);

        System.out.println("\n✓ Намисто успішно створено!");
        System.out.println("  ID намиста: " + necklace.getNecklaceId());
    }
}