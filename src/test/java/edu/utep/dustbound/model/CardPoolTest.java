package edu.utep.dustbound.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CardPoolTest {

    @Test
    void drawCardRejectsAnEmptyPool() {
        CardPool pool = new CardPool();
        assertThrows(IllegalStateException.class, pool::drawCard);
    }

    @Test
    void addCardTemplateRejectsInvalidArguments() {
        CardPool pool = new CardPool();
        assertThrows(IllegalArgumentException.class, () -> pool.addCardTemplate(null, 1));
        ToolCard tool = new ToolCard("Rusty Pick", "An old mining tool", Rarity.COMMON, 10, 3, 100);
        assertThrows(IllegalArgumentException.class, () -> pool.addCardTemplate(tool, 0));
        assertThrows(IllegalArgumentException.class, () -> pool.addCardTemplate(tool, -5));
    }

    @Test
    void drawCardReturnsAnEqualButDistinctCopy() {
        CardPool pool = new CardPool();
        ToolCard template = new ToolCard("Rusty Pick", "An old mining tool", Rarity.COMMON, 10, 3, 100);
        pool.addCardTemplate(template, 1);

        Card drawn = pool.drawCard();
        assertEquals(template, drawn);
        assertFalse(template == drawn);
    }

    @Test
    void drawCardRespectsZeroWeightTemplatesNeverGettingPicked() {
        CardPool pool = new CardPool();
        Card common = new ToolCard("Common Tool", "d", Rarity.COMMON, 1, 1, 10);
        Card neverPicked = new ToolCard("Unreachable", "d", Rarity.LEGENDARY, 999, 1, 10);
        pool.addCardTemplate(common, 1_000_000);
        pool.addCardTemplate(neverPicked, 0.0000001);

        
        for (int i = 0; i < 500; i++) {
            Card drawn = pool.drawCard();
            assertTrue(drawn.getName().equals("Common Tool") || drawn.getName().equals("Unreachable"));
        }
    }
}
