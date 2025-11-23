package com.gemstones.model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

//Клас для управління каталогом дорогоцінних каменів
public class GemstonesCatalog {

    private List<Gemstone> gemstones;

    public GemstonesCatalog() {
        this.gemstones = new ArrayList<>();
    }

    public void addGemstone(Gemstone gemstone) {
        if (gemstone != null) {
            gemstones.add(gemstone);
        }
    }

    public boolean removeGemstone(int id) {
        return gemstones.removeIf(g -> g.getGemstoneId() == id);
    }

    public Gemstone findById(int id) {
        return gemstones.stream()
                .filter(g -> g.getGemstoneId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<Gemstone> getAllGemstones() {
        return new ArrayList<>(gemstones);
    }

    public List<Gemstone> searchByName(String name) {
        String lowerName = name.toLowerCase();
        return gemstones.stream()
                .filter(g -> g.getName().toLowerCase().contains(lowerName))
                .collect(Collectors.toList());
    }

    public List<Gemstone> filterByCategory(GemstoneCategory category) {
        return gemstones.stream()
                .filter(g -> g.getCategory() == category)
                .collect(Collectors.toList());
    }

    //Виводить каталог у табличному вигляді
    public void printCatalog() {
        if (gemstones.isEmpty()) {
            System.out.println("\nКаталог порожній.");
            return;
        }

        System.out.println("\n╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║                      КАТАЛОГ КАМЕНІВ                       ║");
        System.out.println("╠═══════════════════════════════════════════════════════════╣");
        System.out.println("║ Всього каменів: " + gemstones.size());
        System.out.println("╚═══════════════════════════════════════════════════════════╝\n");

        for (Gemstone gemstone : gemstones) {
            System.out.printf("ID: %-3d | %-20s | %-15s | %6.2f карат | $%-8.2f%n",
                    gemstone.getGemstoneId(),
                    gemstone.getName(),
                    gemstone.getCategoryName(),
                    gemstone.getWeight(),
                    gemstone.calculateTotalPrice());
        }
    }

    //Збереження каталогу у файл
    public void saveToFile(String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(gemstones);
            System.out.println("✓ Каталог успішно збережено у файл: " + filename);
        }
    }

    //Завантаження каталогу з файлу
    @SuppressWarnings("unchecked")
    public void loadFromFile(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            gemstones = (List<Gemstone>) ois.readObject();
            System.out.println("✓ Каталог успішно завантажено з файлу: " + filename);
            System.out.println("  Завантажено " + gemstones.size() + " каменів.");
        }
    }

    public int getSize() {
        return gemstones.size();
    }
}
