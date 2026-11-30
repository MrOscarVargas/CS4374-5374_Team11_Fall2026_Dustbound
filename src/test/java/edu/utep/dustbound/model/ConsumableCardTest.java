package edu.utep.dustbound.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import edu.utep.dustbound.economy.Player;

/** TC-CARD-03: Contract 3.3.1 applyEffect, tested directly on ConsumableCard/Player. */
class ConsumableCardTest {

    @Test
    void applyEffectCreditsScrapAndMarksConsumed() {
        Player player = new Player(0);
        ConsumableCard medkit = new ConsumableCard("Medkit", "d", Rarity.COMMON, 10, 20);

        medkit.applyEffect(player);

        assertEquals(20, player.getScrap());
        assertTrue(medkit.isConsumed());
    }

    @Test
    void applyEffectRejectsReuseOnTheSameInstance() {
        Player player = new Player(0);
        ConsumableCard medkit = new ConsumableCard("Medkit", "d", Rarity.COMMON, 10, 20);
        medkit.applyEffect(player);

        assertThrows(IllegalStateException.class, () -> medkit.applyEffect(player));
        // No further state change on the second call.
        assertEquals(20, player.getScrap());
    }
}
