package com.gemstones.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

//Клас для представлення намиста з дорогоцінного каміння
public class Necklace {

    private static int nextId = 1;

    private int necklaceId;
    private String name;
    private List<Gemstone> gemstones;
    private Date creationDate;
    private String description;

    public Necklace(String name, String description) {
        this.necklaceId = nextId++;
        this.name = name;
        this.gemstones = new ArrayList<>();
        this.creationDate = new Date();
        this.description = description;
    }

    public boolean addGemstone(Gemstone gemstone) {
        if (gemstone == null) {
            return false;
        }
        return gemstones.add(gemstone);
    }

    public boolean removeGemstone(Gemstone gemstone) {
        return gemstones.remove(gemstone);
    }

    public boolean removeGemstoneById(int id) {
        return gemstones.removeIf(g -> g.getGemstoneId() == id);
    }

    public double getTotalWeight() {
        return gemstones.stream()
                .mapToDouble(Gemstone::getWeight)
                .sum();
    }

    public double getTotalPrice() {
        return gemstones.stream()
                .mapToDouble(Gemstone::calculateTotalPrice)
                .sum();
    }

    public void sortByPrice() {
        gemstones.sort(Comparator.comparingDouble(Gemstone::calculateTotalPrice).reversed());
    }

    public void sortByWeight() {
        gemstones.sort(Comparator.comparingDouble(Gemstone::getWeight).reversed());
    }

    public void sortByTransparency() {
        gemstones.sort(Comparator.comparingDouble(Gemstone::getTransparency).reversed());
    }

    public void sortByName() {
        gemstones.sort(Comparator.comparing(Gemstone::getName));
    }

    //Знаходить камені з прозорістю в заданому діапазоні
    public List<Gemstone> findByTransparency(double min, double max) {
        return gemstones.stream()
                .filter(g -> g.getTransparency() >= min && g.getTransparency() <= max)
                .collect(Collectors.toList());
    }

    //Виводить повну інформацію про намисто в консоль
    public void printNecklaceInfo() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║                    ІНФОРМАЦІЯ ПРО НАМИСТО                  ║");
        System.out.println("╠═══════════════════════════════════════════════════════════╣");
        System.out.println("║ ID: " + necklaceId);
        System.out.println("║ Назва: " + name);
        System.out.println("║ Дата створення: " + creationDate);
        if (description != null && !description.isEmpty()) {
            System.out.println("║ Опис: " + description);
        }
        System.out.println("║ Кількість каменів: " + gemstones.size());
        System.out.println("║ Загальна вага: " + String.format("%.2f", getTotalWeight()) + " карат");
        System.out.println("║ Загальна вартість: $" + String.format("%.2f", getTotalPrice()));
        System.out.println("╚═══════════════════════════════════════════════════════════╝");

        if (!gemstones.isEmpty()) {
            System.out.println("\nКамені в намисті:");
            for (int i = 0; i < gemstones.size(); i++) {
                Gemstone g = gemstones.get(i);
                System.out.println((i + 1) + ". " + g.getName() +
                        " (" + g.getCategoryName() + ") - " +
                        g.getWeight() + " карат, $" +
                        String.format("%.2f", g.calculateTotalPrice()));
            }
        } else {
            System.out.println("\nНамисто порожнє.");
        }
    }

    // Getters
    public int getNecklaceId() { return necklaceId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Gemstone> getGemstones() { return gemstones; }
    public Date getCreationDate() { return creationDate; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}