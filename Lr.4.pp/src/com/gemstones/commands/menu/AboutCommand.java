package com.gemstones.commands.menu;

import com.gemstones.commands.Command;

public class AboutCommand implements Command {

    @Override
    public String getKey() {
        return "about";
    }

    @Override
    public String getDescription() {
        return "Інформація про програму";
    }

    @Override
    public void execute(String[] args) {
        System.out.println("\n╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║              СИСТЕМА УПРАВЛІННЯ ДОРОГОЦІННИМИ             ║");
        System.out.println("║                  ТА НАПІВКОШТОВНИМИ КАМЕНЯМИ              ║");
        System.out.println("╠═══════════════════════════════════════════════════════════╣");
        System.out.println("║  Автор: Юрків Юрій                                        ║");
        System.out.println("║  Група: ОІ-25                                             ║");
        System.out.println("║  Варіант: 6                                               ║");
        System.out.println("╠═══════════════════════════════════════════════════════════╣");
        System.out.println("║  Функціонал:                                              ║");
        System.out.println("║  - Управління каталогом дорогоцінних каменів              ║");
        System.out.println("║  - Створення та редагування намист                        ║");
        System.out.println("║  - Розрахунок ваги та вартості                            ║");
        System.out.println("║  - Сортування та пошук за параметрами                     ║");
        System.out.println("║  - Збереження та завантаження даних                       ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
    }
}