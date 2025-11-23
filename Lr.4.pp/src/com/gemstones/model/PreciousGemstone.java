package com.gemstones.model;

//Клас для представлення дорогоцінних каменів найвищої категорії.
public class PreciousGemstone extends Gemstone {

    private String cut;  // огранювання

    //Конструктор для створення дорогоцінного каменя
    public PreciousGemstone(String name, double weight, double transparency, String color,
                            String clarity, double pricePerCarat, String origin,
                            String description, String cut) {
        super(name, weight, transparency, color, clarity, pricePerCarat, origin, description);
        this.cut = cut;
    }

    @Override
    public GemstoneCategory getCategory() {
        return GemstoneCategory.PRECIOUS;
    }

    @Override
    public String getCategoryName() {
        return getCategory().getDisplayName();
    }

    @Override
    protected void printSpecificInfo() {
        System.out.println("│ Огранювання: " + cut);
    }

    public String getCut() { return cut; }
    public void setCut(String cut) { this.cut = cut; }
}