package com.gemstones.commands.menu;

import com.gemstones.commands.Command;
import com.gemstones.menu.Menu;

public class CatalogMenuCommand implements Command {

    private final Menu catalogMenu;

    public CatalogMenuCommand(Menu catalogMenu) {
        this.catalogMenu = catalogMenu;
    }

    @Override
    public String getKey() {
        return "catalog";
    }

    @Override
    public String getDescription() {
        return "Перейти до меню управління каталогом";
    }

    @Override
    public void execute(String[] args) {
        System.out.println("\nПерехід до меню каталогу...\n");
        catalogMenu.run();
        System.out.println("\nПовернення до головного меню...");
    }
}
