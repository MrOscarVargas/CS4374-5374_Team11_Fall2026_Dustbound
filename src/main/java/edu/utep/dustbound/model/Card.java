package edu.utep.dustbound.model;

/** Shared card data; implementation contracts will be completed in Sprint 2. */
public abstract class Card {
    private final String name;
    private final String description;
    private final Rarity rarity;
    private final int baseValue;

    protected Card(String name, String description, Rarity rarity, int baseValue) {
        this.name = name;
        this.description = description;
        this.rarity = rarity;
        this.baseValue = baseValue;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public Rarity getRarity() { return rarity; }
    public int getBaseValue() { return baseValue; }
}
