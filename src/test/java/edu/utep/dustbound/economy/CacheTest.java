package edu.utep.dustbound.economy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;

import edu.utep.dustbound.model.Card;
import edu.utep.dustbound.model.CardPool;
import edu.utep.dustbound.model.Rarity;
import edu.utep.dustbound.model.ToolCard;

/** TC-ECON-01 and TC-ECON-08: direct coverage of Cache.open (4.2.1) and getPrice (4.2.2). */
class CacheTest {

    @Test
    void openRejectsNullPool() {
        Cache cache = new Cache(50, 3);
        assertThrows(IllegalArgumentException.class, () -> cache.open(null));
    }

    @Test
    void openRejectsAnEmptyPool() {
        Cache cache = new Cache(50, 3);
        assertThrows(IllegalStateException.class, () -> cache.open(new CardPool()));
    }

    @Test
    void openReturnsExactlyCardsPerCacheCards() {
        Cache cache = new Cache(50, 3);
        CardPool pool = new CardPool();
        pool.addCardTemplate(new ToolCard("Rusty Pick", "d", Rarity.COMMON, 10, 3, 100), 1);

        List<Card> drawn = cache.open(pool);

        assertEquals(3, drawn.size());
    }

    @Test
    void getPriceReturnsStoredPriceUnchangedEvenAfterOpening() {
        Cache cache = new Cache(50, 3);
        assertEquals(50, cache.getPrice());

        CardPool pool = new CardPool();
        pool.addCardTemplate(new ToolCard("Rusty Pick", "d", Rarity.COMMON, 10, 3, 100), 1);
        cache.open(pool);

        assertEquals(50, cache.getPrice());
    }
}
