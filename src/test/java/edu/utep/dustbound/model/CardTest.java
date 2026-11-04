package edu.utep.dustbound.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class CardTest {
    @Test
    void cardStoresSharedProperties() {
        Card card = new ConsumableCard("Medkit", "Restores supplies", Rarity.UNCOMMON, 25);
        assertEquals("Medkit", card.getName());
        assertEquals(Rarity.UNCOMMON, card.getRarity());
        assertEquals(25, card.getBaseValue());
    }
}
