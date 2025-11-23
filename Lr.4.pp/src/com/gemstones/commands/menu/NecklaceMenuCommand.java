package com.gemstones.commands.menu;

import com.gemstones.commands.Command;
import com.gemstones.menu.Menu;

public class NecklaceMenuCommand implements Command {

    private final Menu necklaceMenu;

    public NecklaceMenuCommand(Menu necklaceMenu) {
        this.necklaceMenu = necklaceMenu;
    }

    @Override
    public String getKey() {
        return "necklace";
    }

    @Override
    public String getDescription() {
        return "Перейти до меню управління намистом";
    }

    @Override
    public void execute(String[] args) {
        System.out.println("\nПерехід до меню намиста...\n");
        necklaceMenu.run();
        System.out.println("\nПовернення до головного меню...");
    }
}