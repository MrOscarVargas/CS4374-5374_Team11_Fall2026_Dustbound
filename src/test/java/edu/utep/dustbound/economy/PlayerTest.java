package edu.utep.dustbound.economy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import edu.utep.dustbound.model.Card;
import edu.utep.dustbound.model.CardPool;
import edu.utep.dustbound.model.ConsumableCard;
import edu.utep.dustbound.model.Rarity;
import edu.utep.dustbound.model.ToolCard;

class PlayerTest {

    @Test
    void openCacheThrowsWhenScrapIsInsufficient() {
        Player player = new Player(10);
        Cache cache = new Cache(50, 3);
        CardPool pool = new CardPool();
        pool.addCardTemplate(new ToolCard("Rusty Pick", "d", Rarity.COMMON, 10, 3, 100), 1);

        assertThrows(InsufficientScrapException.class, () -> player.openCache(cache, pool));
        assertEquals(10, player.getScrap()); 
    }

    @Test
    void openCacheSpendsScrapAndAddsDrawnCardsToCollection() {
        Player player = new Player(100);
        Cache cache = new Cache(50, 3);
        CardPool pool = new CardPool();
        pool.addCardTemplate(new ToolCard("Rusty Pick", "d", Rarity.COMMON, 10, 3, 100), 1);

        var drawn = player.openCache(cache, pool);

        assertEquals(3, drawn.size());
        assertEquals(50, player.getScrap());
        assertEquals(3, player.getCollection().getCount(drawn.get(0)));
    }

    @Test
    void repeatedCacheOpensAccumulateDuplicatesInCollection() {
        /** TC-INT-01: duplicates accumulate across repeated Cache opens. */
        Player player = new Player(300);
        Cache cache = new Cache(50, 3);
        CardPool pool = new CardPool();
        Card template = new ToolCard("Rusty Pick", "d", Rarity.COMMON, 10, 3, 100);
        pool.addCardTemplate(template, 1); 

        player.openCache(cache, pool);
        player.openCache(cache, pool);
        player.openCache(cache, pool);

        assertEquals(9, player.getCollection().getCount(template)); 
        assertEquals(1, player.getCollection().getUniqueCount()); 
        assertEquals(150, player.getScrap()); // 300 - 3*50
    }

    @Test
    void sellDuplicateCreditsHalfBaseValueAndReturnsZeroWhenNoDuplicateExists() {
        Player player = new Player(0);
        Card card = new ToolCard("Rusty Pick", "d", Rarity.COMMON, 10, 3, 100);

        assertEquals(0, player.sellDuplicate(card)); 

        player.getCollection().addCard(card);
        assertEquals(0, player.sellDuplicate(card)); 

        player.getCollection().addCard(card);
        int credited = player.sellDuplicate(card); 
        assertEquals(5, credited); 
        assertEquals(5, player.getScrap());
        assertEquals(1, player.getCollection().getCount(card));
    }

    @Test
    void useConsumableAppliesScrapBonusAndRemovesOneCopy() {
        Player player = new Player(0);
        ConsumableCard medkit = new ConsumableCard("Medkit", "d", Rarity.COMMON, 10, 20);
        player.getCollection().addCard(medkit);

        assertTrue(player.useConsumable(medkit));
        assertEquals(20, player.getScrap());
        assertEquals(0, player.getCollection().getCount(medkit));
    }

    @Test
    void useConsumableReturnsFalseWhenNotOwned() {
        Player player = new Player(0);
        ConsumableCard medkit = new ConsumableCard("Medkit", "d", Rarity.COMMON, 10, 20);

        assertFalse(player.useConsumable(medkit));
        assertEquals(0, player.getScrap());
    }

    @Test
    void useConsumableOnASecondDuplicateStillWorksDespiteSharedCardIdentity() {
        /** Using one duplicate must not disable the others (applyEffectFresh). */
        Player player = new Player(0);
        ConsumableCard medkit = new ConsumableCard("Medkit", "d", Rarity.COMMON, 10, 20);
        player.getCollection().addCard(medkit);
        player.getCollection().addCard(new ConsumableCard("Medkit", "d", Rarity.COMMON, 10, 20));

        assertTrue(player.useConsumable(medkit));
        assertEquals(1, player.getCollection().getCount(medkit));
        assertTrue(player.useConsumable(medkit)); 
        assertEquals(40, player.getScrap());
        assertEquals(0, player.getCollection().getCount(medkit));
    }
}
