package com.gemstones.model;

//Клас для представлення напівкоштовних каменів.
public class SemiPreciousGemstone extends Gemstone {

    private double hardness;  // твердість за шкалою Мооса (1-10)

    public SemiPreciousGemstone(String name, double weight, double transparency, String color,
                                String clarity, double pricePerCarat, String origin,
                                String description, double hardness) {
        super(name, weight, transparency, color, clarity, pricePerCarat, origin, description);
        this.hardness = hardness;
    }

    @Override
    public GemstoneCategory getCategory() {
        return GemstoneCategory.SEMI_PRECIOUS;
    }

    @Override
    public String getCategoryName() {
        return getCategory().getDisplayName();
    }

    @Override
    protected void printSpecificInfo() {
        System.out.println("│ Твердість (Мооса): " + hardness);
    }

    public double getHardness() { return hardness; }
    public void setHardness(double hardness) { this.hardness = hardness; }
}