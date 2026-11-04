package edu.utep.dustbound.model;

public class ToolCard extends Card {
    private final int attackPower;
    private int durability;

    public ToolCard(String name, String description, Rarity rarity, int baseValue,
                    int attackPower, int durability) {
        super(name, description, rarity, baseValue);
        this.attackPower = attackPower;
        this.durability = durability;
    }

    public int getAttackPower() { return attackPower; }
    public int getDurability() { return durability; }
    /** TODO: Implement the SDD wear contract if retained for Increment 1. */
    public void applyWear(int wear) { throw new UnsupportedOperationException("TODO: applyWear"); }
    public boolean isBroken() { throw new UnsupportedOperationException("TODO: isBroken"); }
}
