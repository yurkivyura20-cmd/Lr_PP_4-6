package com.gemstones.model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

//Клас для управління колекцією намист
public class NecklaceManager {

    private List<Necklace> necklaces;
    private GemstonesCatalog catalog;

    public NecklaceManager(GemstonesCatalog catalog) {
        this.necklaces = new ArrayList<>();
        this.catalog = catalog;
    }

    public Necklace createNecklace(String name, String description) {
        Necklace necklace = new Necklace(name, description);
        necklaces.add(necklace);
        return necklace;
    }

    public boolean deleteNecklace(int id) {
        return necklaces.removeIf(n -> n.getNecklaceId() == id);
    }

    public Necklace findById(int id) {
        return necklaces.stream()
                .filter(n -> n.getNecklaceId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<Necklace> getAllNecklaces() {
        return new ArrayList<>(necklaces);
    }

    //Виводить список намист
    public void printAllNecklaces() {
        if (necklaces.isEmpty()) {
            System.out.println("\nНемає створених намист.");
            return;
        }

        System.out.println("\n╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║                      СПИСОК НАМИСТ                         ║");
        System.out.println("╠═══════════════════════════════════════════════════════════╣");
        System.out.println("║ Всього намист: " + necklaces.size());
        System.out.println("╚═══════════════════════════════════════════════════════════╝\n");

        for (Necklace necklace : necklaces) {
            System.out.printf("ID: %-3d | %-25s | Каменів: %-3d | Вага: %6.2f карат | $%-10.2f%n",
                    necklace.getNecklaceId(),
                    necklace.getName(),
                    necklace.getGemstones().size(),
                    necklace.getTotalWeight(),
                    necklace.getTotalPrice());
        }
    }

    public void saveToFile(String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(necklaces);
            System.out.println("✓ Намиста успішно збережено у файл: " + filename);
        }
    }

    @SuppressWarnings("unchecked")
    public void loadFromFile(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            necklaces = (List<Necklace>) ois.readObject();
            System.out.println("✓ Намиста успішно завантажено з файлу: " + filename);
            System.out.println("  Завантажено " + necklaces.size() + " намист.");
        }
    }

    public GemstonesCatalog getCatalog() {
        return catalog;
    }
}