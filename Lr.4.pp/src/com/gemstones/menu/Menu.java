package com.gemstones.menu;

import com.gemstones.commands.Command;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//Клас, що відповідає за управління консольним меню програми
public class Menu {

    private final Map<String, Command> commands;
    private final Scanner scanner;
    private boolean running;
    private final String menuName;

    //Конструктор меню
    public Menu(String menuName) {
        this.menuName = menuName;
        this.commands = new HashMap<>();
        this.scanner = new Scanner(System.in);
        this.running = false;
    }

    //Реєструє команду в меню
    public void registerCommand(Command command) {
        commands.put(command.getKey().toLowerCase(), command);
    }

    //Запускає меню в циклі
    public void run() {
        running = true;
        printWelcome();

        while (running) {
            System.out.print("\n> ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                continue;
            }

            String[] parts = input.split("\\s+");
            String commandKey = parts[0].toLowerCase();
            String[] args = new String[parts.length - 1];
            System.arraycopy(parts, 1, args, 0, args.length);

            if (commandKey.equals("help")) {
                showHelp();
                continue;
            }

            if (commandKey.equals("exit")) {
                exit();
                continue;
            }

            Command command = commands.get(commandKey);
            if (command != null) {
                try {
                    command.execute(args);
                } catch (Exception e) {
                    System.out.println("Помилка виконання команди: " + e.getMessage());
                }
            } else {
                System.out.println("Невідома команда: " + commandKey);
                System.out.println("Введіть 'help' для перегляду доступних команд");
            }
        }
    }

    //Виводить привітання та інструкції
    private void printWelcome() {
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║  " + centerText(menuName, 55) + "  ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
        System.out.println("\nВведіть 'help' для перегляду доступних команд");
        System.out.println("Введіть 'exit' для виходу з програми");
    }

    private void showHelp() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║                    ДОВІДКА ПО КОМАНДАХ                    ║");
        System.out.println("╠═══════════════════════════════════════════════════════════╣");
        System.out.println("║  help           - Показати цю довідку                     ║");
        System.out.println("║  exit           - Вийти з програми                        ║");
        System.out.println("╠═══════════════════════════════════════════════════════════╣");

        for (Command command : commands.values()) {
            String line = String.format("║  %-14s - %-42s ║",
                    command.getKey(),
                    truncate(command.getDescription(), 42));
            System.out.println(line);
        }

        System.out.println("╚═══════════════════════════════════════════════════════════╝");
    }

    private void exit() {
        System.out.println("\nДякуємо за використання програми!");
        System.out.println("До побачення!");
        running = false;
    }

    //Центрує текст
    private String centerText(String text, int width) {
        if (text.length() >= width) {
            return text.substring(0, width);
        }
        int padding = (width - text.length()) / 2;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < padding; i++) {
            sb.append(" ");
        }
        sb.append(text);
        while (sb.length() < width) {
            sb.append(" ");
        }
        return sb.toString();
    }

    private String truncate(String text, int maxLength) {
        if (text.length() <= maxLength) {
            return text;
        }
        return text.substring(0, maxLength - 3) + "...";
    }

    public Scanner getScanner() {
        return scanner;
    }
}