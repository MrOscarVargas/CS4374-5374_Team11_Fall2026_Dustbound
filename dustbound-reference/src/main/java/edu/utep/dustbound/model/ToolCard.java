package edu.utep.dustbound.model;

/**
 * SDD section 3.4 - ToolCard. Collectible stat card with an attack power
 * rating and a durability stat that can take wear. Implements exactly
 * Contracts 3.4.1-3.4.4 below, with no other gameplay mechanic attached.
 */
public class ToolCard extends Card {

    private final int attackPower;

    /** Construction-time durability, so copy() always resets to pristine. */
    private final int maxDurability;
    private int durability;

    public ToolCard(String name, String description, Rarity rarity, int baseValue,
            int attackPower, int durability) {
        super(name, description, rarity, baseValue);
        this.attackPower = attackPower;
        this.maxDurability = durability;
        this.durability = durability;
    }

    /**
     * Contract 3.4.1: no precondition, returns the stored power rating, no state
     * change.
     */
    public int getAttackPower() {
        return attackPower;
    }

    /**
     * Contract 3.4.2: no precondition, returns the stored durability, no state
     * change.
     */
    public int getDurability() {
        return durability;
    }

    /**
     * Always copies from maxDurability, so a worn template still yields a pristine
     * copy.
     */
    @Override
    Card copy() {
        return new ToolCard(getName(), getDescription(), getRarity(), getBaseValue(), attackPower, maxDurability);
    }

    /**
     * Contract 3.4.3 (applyWear): Design by Contract worked example (see SDD 1.6).
     * Precondition: wear >= 0. Postcondition: durability -= wear, floored at 0.
     */
    public void applyWear(int wear) {
        if (wear < 0) {
            throw new IllegalArgumentException(
                    "Contract precondition violated: wear must be >= 0, got " + wear);
        }
        durability = Math.max(0, durability - wear);
    }

    /**
     * Contract 3.4.4: no precondition, returns true if and only if durability <= 0.
     */
    public boolean isBroken() {
        return durability <= 0;
    }
}
