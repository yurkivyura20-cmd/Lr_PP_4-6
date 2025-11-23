package com.gemstones.model;

//Клас для представлення виробних (декоративних) каменів
public class OrnamentalGemstone extends Gemstone {

    private String pattern;  // візерунок/текстура

    public OrnamentalGemstone(String name, double weight, double transparency, String color,
                              String clarity, double pricePerCarat, String origin,
                              String description, String pattern) {
        super(name, weight, transparency, color, clarity, pricePerCarat, origin, description);
        this.pattern = pattern;
    }

    @Override
    public GemstoneCategory getCategory() {
        return GemstoneCategory.ORNAMENTAL;
    }

    @Override
    public String getCategoryName() {
        return getCategory().getDisplayName();
    }

    @Override
    protected void printSpecificInfo() {
        System.out.println("│ Візерунок: " + pattern);
    }

    public String getPattern() { return pattern; }
    public void setPattern(String pattern) { this.pattern = pattern; }
}