package edu.utep.dustbound.model;

import java.util.Objects;

/**
 * SDD section 3.2 - Card. Abstract base holding shared card data: name,
 * description, rarity, and base value. equals()/hashCode() compare by
 * concrete subclass plus these fields, so Collection can recognize
 * duplicate draws of the same template (SDD 4.3.1-4.3.4).
 */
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

    /**
     * Contract 3.2.1: no precondition, returns the stored name, no state change.
     */
    public String getName() {
        return name;
    }

    /** Not a numbered SDD contract, but part of Card's listed responsibilities. */
    public String getDescription() {
        return description;
    }

    /**
     * Contract 3.2.2: no precondition, returns the stored rarity, no state change.
     */
    public Rarity getRarity() {
        return rarity;
    }

    /**
     * Contract 3.2.3: no precondition, returns the stored base value, no state
     * change.
     */
    public int getBaseValue() {
        return baseValue;
    }

    /**
     * Returns a fresh instance so CardPool.drawCard() never hands out the shared
     * template.
     */
    abstract Card copy();

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Card other = (Card) o;
        return baseValue == other.baseValue
                && rarity == other.rarity
                && Objects.equals(name, other.name)
                && Objects.equals(description, other.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), name, description, rarity, baseValue);
    }
}
