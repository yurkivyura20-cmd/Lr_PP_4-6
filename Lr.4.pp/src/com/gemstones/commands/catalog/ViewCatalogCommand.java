package com.gemstones.commands.catalog;

import com.gemstones.commands.Command;
import com.gemstones.model.GemstonesCatalog;

public class ViewCatalogCommand implements Command {

    private final GemstonesCatalog catalog;

    public ViewCatalogCommand(GemstonesCatalog catalog) {
        this.catalog = catalog;
    }

    @Override
    public String getKey() {
        return "view";
    }

    @Override
    public String getDescription() {
        return "Переглянути всі камені в каталозі";
    }

    @Override
    public void execute(String[] args) {
        catalog.printCatalog();
    }
}
