package com.gemstones.model;

//Абстрактний базовий клас для всіх типів дорогоцінного каміння.
public abstract class Gemstone {

    private static int nextId = 1;

    private int gemstoneId;
    private String name;
    private double weight;           // в каратах
    private double transparency;     // 0-100%
    private String color;
    private String clarity;          // чистота
    private double pricePerCarat;    // ціна за карат
    private String origin;           // походження
    private String description;

    //Конструктор для створення об'єкта каменя з усіма параметрами.
    public Gemstone(String name, double weight, double transparency, String color,
                    String clarity, double pricePerCarat, String origin, String description) {
        this.gemstoneId = nextId++;
        this.name = name;
        this.weight = weight;
        this.transparency = transparency;
        this.color = color;
        this.clarity = clarity;
        this.pricePerCarat = pricePerCarat;
        this.origin = origin;
        this.description = description;
    }

    //Розраховує загальну вартість каменя.
    public double calculateTotalPrice() {
        return weight * pricePerCarat;
    }

    //Виводить користувачу повну інформацію про камінь.
    public void printInfo() {
        System.out.println("┌─────────────────────────────────────────────────────────┐");
        System.out.println("│ ID: " + gemstoneId);
        System.out.println("│ Назва: " + name);
        System.out.println("│ Категорія: " + getCategoryName());
        System.out.println("│ Вага: " + weight + " карат");
        System.out.println("│ Прозорість: " + transparency + "%");
        System.out.println("│ Колір: " + color);
        System.out.println("│ Чистота: " + clarity);
        System.out.println("│ Ціна за карат: $" + pricePerCarat);
        System.out.println("│ Загальна вартість: $" + String.format("%.2f", calculateTotalPrice()));
        System.out.println("│ Походження: " + origin);
        if (description != null && !description.isEmpty()) {
            System.out.println("│ Опис: " + description);
        }
        printSpecificInfo();
        System.out.println("└─────────────────────────────────────────────────────────┘");
    }

    protected abstract void printSpecificInfo();
    public abstract GemstoneCategory getCategory();
    public abstract String getCategoryName();

    // Getters and Setters
    public int getGemstoneId() { return gemstoneId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
    public double getTransparency() { return transparency; }
    public void setTransparency(double transparency) { this.transparency = transparency; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public String getClarity() { return clarity; }
    public void setClarity(String clarity) { this.clarity = clarity; }
    public double getPricePerCarat() { return pricePerCarat; }
    public void setPricePerCarat(double pricePerCarat) { this.pricePerCarat = pricePerCarat; }
    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}