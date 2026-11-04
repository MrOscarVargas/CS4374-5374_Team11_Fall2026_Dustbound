package edu.utep.dustbound.model;

import edu.utep.dustbound.economy.Player;

public class ConsumableCard extends Card {
    public ConsumableCard(String name, String description, Rarity rarity, int baseValue) {
        super(name, description, rarity, baseValue);
    }

    /** TODO: Define consumption rules and effects with the team. */
    public void applyEffect(Player player) {
        throw new UnsupportedOperationException("TODO: implement applyEffect");
    }
}
