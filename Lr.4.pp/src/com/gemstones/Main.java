package com.gemstones;

import com.gemstones.commands.catalog.*;
import com.gemstones.commands.necklace.*;
import com.gemstones.commands.menu.*;
import com.gemstones.menu.Menu;
import com.gemstones.model.*;

//Головний клас програми
public class Main {

    public static void main(String[] args) {
        // Ініціалізація моделі даних
        GemstonesCatalog catalog = new GemstonesCatalog();
        NecklaceManager necklaceManager = new NecklaceManager(catalog);

        // Додавання демо-даних
        addSampleData(catalog);

        // Створення головного меню
        Menu mainMenu = new Menu("СИСТЕМА УПРАВЛІННЯ ДОРОГОЦІННИМИ КАМЕНЯМИ");

        // Створення підменю для каталогу
        Menu catalogMenu = createCatalogMenu(catalog);

        // Створення підменю для намиста
        Menu necklaceMenu = createNecklaceMenu(necklaceManager);

        // Реєстрація команд головного меню
        mainMenu.registerCommand(new CatalogMenuCommand(catalogMenu));
        mainMenu.registerCommand(new NecklaceMenuCommand(necklaceMenu));
        mainMenu.registerCommand(new AboutCommand());

        // Запуск програми
        mainMenu.run();
    }

    //Створює та налаштовує меню каталогу
    private static Menu createCatalogMenu(GemstonesCatalog catalog) {
        Menu catalogMenu = new Menu("МЕНЮ КАТАЛОГУ КАМЕНІВ");

        // Реєстрація команд каталогу з реальною логікою
        catalogMenu.registerCommand(new AddGemstoneCommand(catalogMenu.getScanner(), catalog));
        catalogMenu.registerCommand(new ViewCatalogCommand(catalog));
        catalogMenu.registerCommand(new DeleteGemstoneCommand(catalogMenu.getScanner(), catalog));
        catalogMenu.registerCommand(new EditGemstoneCommand(catalogMenu.getScanner(), catalog));
        catalogMenu.registerCommand(new SearchGemstoneCommand(catalogMenu.getScanner(), catalog));
        catalogMenu.registerCommand(new LoadCatalogCommand(catalogMenu.getScanner(), catalog));
        catalogMenu.registerCommand(new SaveCatalogCommand(catalogMenu.getScanner(), catalog));

        return catalogMenu;
    }

    //Створює та налаштовує меню намиста
    private static Menu createNecklaceMenu(NecklaceManager manager) {
        Menu necklaceMenu = new Menu("МЕНЮ УПРАВЛІННЯ НАМИСТОМ");

        // Реєстрація команд намиста з реальною логікою
        necklaceMenu.registerCommand(new CreateNecklaceCommand(necklaceMenu.getScanner(), manager));
        necklaceMenu.registerCommand(new ViewNecklaceCommand(necklaceMenu.getScanner(), manager));
        necklaceMenu.registerCommand(new AddToNecklaceCommand(necklaceMenu.getScanner(), manager));
        necklaceMenu.registerCommand(new RemoveFromNecklaceCommand(necklaceMenu.getScanner(), manager));
        necklaceMenu.registerCommand(new DeleteNecklaceCommand(necklaceMenu.getScanner(), manager));
        necklaceMenu.registerCommand(new CalculateWeightCommand(necklaceMenu.getScanner(), manager));
        necklaceMenu.registerCommand(new CalculatePriceCommand(necklaceMenu.getScanner(), manager));
        necklaceMenu.registerCommand(new SortNecklaceCommand(necklaceMenu.getScanner(), manager));
        necklaceMenu.registerCommand(new FindByTransparencyCommand(necklaceMenu.getScanner(), manager));

        return necklaceMenu;
    }

    //Додає демо-дані для тестування
    private static void addSampleData(GemstonesCatalog catalog) {
        // Дорогоцінні камені
        catalog.addGemstone(new PreciousGemstone(
                "Алмаз", 2.5, 98.0, "Прозорий", "VVS1",
                8000.0, "ПАР", "Найтвердіший природний мінерал", "Brilliant"
        ));

        catalog.addGemstone(new PreciousGemstone(
                "Рубін", 3.0, 85.0, "Червоний", "VS1",
                5000.0, "М'янма", "Різновид корунду", "Oval"
        ));

        catalog.addGemstone(new PreciousGemstone(
                "Сапфір", 2.8, 90.0, "Синій", "VVS2",
                4500.0, "Шрі-Ланка", "Синій корунд", "Cushion"
        ));

        catalog.addGemstone(new PreciousGemstone(
                "Смарагд", 2.2, 75.0, "Зелений", "SI1",
                6000.0, "Колумбія", "Різновид берилу", "Emerald"
        ));

        // Напівкоштовні камені
        catalog.addGemstone(new SemiPreciousGemstone(
                "Аметист", 4.5, 88.0, "Фіолетовий", "VS",
                150.0, "Бразилія", "Різновид кварцу", 7.0
        ));

        catalog.addGemstone(new SemiPreciousGemstone(
                "Топаз", 3.5, 95.0, "Блакитний", "VVS",
                300.0, "Україна", "Прозорий мінерал", 8.0
        ));

        catalog.addGemstone(new SemiPreciousGemstone(
                "Аквамарин", 3.0, 92.0, "Блакитний", "VS",
                250.0, "Бразилія", "Морський берил", 7.5
        ));

        catalog.addGemstone(new SemiPreciousGemstone(
                "Гранат", 2.0, 80.0, "Червоний", "SI",
                100.0, "Індія", "Силікат", 7.5
        ));

        // Виробні камені
        catalog.addGemstone(new OrnamentalGemstone(
                "Бірюза", 5.0, 60.0, "Блакитний", "Непрозора",
                50.0, "Іран", "Декоративний камінь", "Прожилки"
        ));

        catalog.addGemstone(new OrnamentalGemstone(
                "Малахіт", 6.0, 55.0, "Зелений", "Непрозора",
                30.0, "Росія", "Мідний карбонат", "Смуги"
        ));

        catalog.addGemstone(new OrnamentalGemstone(
                "Яшма", 4.0, 50.0, "Червоно-коричневий", "Непрозора",
                20.0, "Китай", "Кремнистий мінерал", "Плями"
        ));

        System.out.println("✓ Завантажено 11 демонстраційних каменів до каталогу");
    }
}