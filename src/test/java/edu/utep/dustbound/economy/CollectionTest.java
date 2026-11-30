package edu.utep.dustbound.economy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import edu.utep.dustbound.model.Card;
import edu.utep.dustbound.model.ConsumableCard;
import edu.utep.dustbound.model.Rarity;
import edu.utep.dustbound.model.ToolCard;

class CollectionTest {

    private Card sampleCard() {
        return new ToolCard("Rusty Pick", "An old mining tool", Rarity.COMMON, 10, 3, 100);
    }

    @Test
    void addCardRejectsNull() {
        Collection collection = new Collection();
        assertThrows(IllegalArgumentException.class, () -> collection.addCard(null));
    }

    @Test
    void addingTwoSeparateDrawsOfTheSameTemplateCountsAsADuplicate() {
        Collection collection = new Collection();
        // Two draws of the same template, per Card.equals()/hashCode().
        Card first = sampleCard();
        Card second = sampleCard();

        collection.addCard(first);
        collection.addCard(second);

        assertEquals(2, collection.getCount(first));
        assertEquals(2, collection.getCount(second));
        assertEquals(1, collection.getUniqueCount());
    }

    @Test
    void getUniqueCountReflectsDistinctTemplatesNotTotalCopies() {
        Collection collection = new Collection();
        assertEquals(0, collection.getUniqueCount());

        Card cardA = sampleCard();
        Card cardB = new ConsumableCard("Medkit", "d", Rarity.COMMON, 10, 20);
        collection.addCard(cardA);
        collection.addCard(cardA);
        collection.addCard(cardA);
        collection.addCard(cardB);

        assertEquals(2, collection.getUniqueCount()); // cardA and cardB, not 4
    }

    @Test
    void getCountIsZeroForAnUnownedCard() {
        Collection collection = new Collection();
        assertEquals(0, collection.getCount(sampleCard()));
    }

    /** Test-first worked example for Contract 4.3.3 (SDD Section 1.6.2). */
    @Test
    void removeDuplicateReturnsTrueAndDecrementsWhenACardHasADuplicate() {
        Collection collection = new Collection();
        Card card = new ConsumableCard("Medkit", "d", Rarity.COMMON, 10, 20);
        collection.addCard(card);
        collection.addCard(card);

        assertTrue(collection.removeDuplicate(card));
        assertEquals(1, collection.getCount(card));
    }

    /** Test-first worked example for Contract 4.3.3 (SDD Section 1.6.2) */
    @Test
    void removeDuplicateReturnsFalseAndMakesNoChangeWhenThereIsNoDuplicate() {
        Collection collection = new Collection();
        Card card = new ConsumableCard("Medkit", "d", Rarity.COMMON, 10, 20);
        collection.addCard(card);

        assertFalse(collection.removeDuplicate(card));
        assertEquals(1, collection.getCount(card));
    }

    @Test
    void removeOneCanSpendTheLastCopyUnlikeRemoveDuplicate() {
        Collection collection = new Collection();
        Card card = sampleCard();

        assertFalse(collection.removeOne(card)); 

        collection.addCard(card);
        collection.addCard(sampleCard()); 
        assertTrue(collection.removeOne(card));
        assertEquals(1, collection.getCount(card));

        assertTrue(collection.removeOne(card)); 
        assertEquals(0, collection.getCount(card));
        assertFalse(collection.removeOne(card));
    }
}
