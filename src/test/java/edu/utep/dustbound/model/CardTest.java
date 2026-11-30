package edu.utep.dustbound.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CardTest {

    @Test
    void cardStoresSharedProperties() {
        Card card = new ConsumableCard("Medkit", "Restores supplies", Rarity.UNCOMMON, 25, 10);
        assertEquals("Medkit", card.getName());
        assertEquals(Rarity.UNCOMMON, card.getRarity());
        assertEquals(25, card.getBaseValue());
    }

    @Test
    void equalsAndHashCodeAreBasedOnTemplateData() {
        Card a = new ConsumableCard("Medkit", "Restores supplies", Rarity.UNCOMMON, 25, 10);
        Card b = new ConsumableCard("Medkit", "Restores supplies", Rarity.UNCOMMON, 25, 10);
        Card different = new ConsumableCard("Grenade", "Boom", Rarity.RARE, 40, 0);

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertFalse(a.equals(different));
    }

    @Test
    void equalsReturnsFalseAcrossDifferentConcreteSubclassesEvenWithMatchingFields() {
        Card toolCard = new ToolCard("Medkit", "Restores supplies", Rarity.UNCOMMON, 25, 1, 100);
        Card consumableCard = new ConsumableCard("Medkit", "Restores supplies", Rarity.UNCOMMON, 25, 10);

        assertFalse(toolCard.equals(consumableCard));
    }

    @Test
    void copyProducesAnEqualButDistinctInstance() {
        ToolCard original = new ToolCard("Rusty Pick", "An old mining tool", Rarity.COMMON, 10, 3, 100);
        original.applyWear(40);
        ToolCard copy = (ToolCard) original.copy();

        assertEquals(original, copy); 
        assertFalse(original == copy); 
        assertEquals(100, copy.getDurability()); 
    }

    // Worked Design by Contract example: ToolCard.applyWear/isBroken

    @Test
    void applyWearReducesDurability() {
        ToolCard tool = new ToolCard("Rusty Pick", "An old mining tool", Rarity.COMMON, 10, 3, 100);
        tool.applyWear(40);
        assertEquals(60, tool.getDurability());
        assertFalse(tool.isBroken());
    }

    @Test
    void applyWearFloorsDurabilityAtZero() {
        ToolCard tool = new ToolCard("Rusty Pick", "An old mining tool", Rarity.COMMON, 10, 3, 20);
        tool.applyWear(999);
        assertEquals(0, tool.getDurability());
        assertTrue(tool.isBroken());
    }

    @Test
    void applyWearFloorsDurabilityAtZeroFromADifferentStartingValue() {
        // TC-CARD-05 step 3: zero floor from a different starting durability
        ToolCard tool = new ToolCard("Rusty Pick", "An old mining tool", Rarity.COMMON, 10, 3, 1);
        tool.applyWear(1);
        assertEquals(0, tool.getDurability());
        assertTrue(tool.isBroken());
    }

    @Test
    void applyWearRejectsNegativeWear() {
        ToolCard tool = new ToolCard("Rusty Pick", "An old mining tool", Rarity.COMMON, 10, 3, 100);
        // Contract 3.4.3 precondition: wear >= 0
        assertThrows(IllegalArgumentException.class, () -> tool.applyWear(-5));
    }

    @Test
    void getAttackPowerAndGetDurabilityReturnStoredValues() {
        ToolCard tool = new ToolCard("Rusty Pick", "An old mining tool", Rarity.COMMON, 10, 7, 100);
        assertEquals(7, tool.getAttackPower());
        assertEquals(100, tool.getDurability());
    }
}
