package edu.utep.dustbound.ui.fx;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import edu.utep.dustbound.model.Rarity;

/**
 * Covers CardArtCatalog's Contract 5.5.1. New for Project Part 3, pulling the
 * "more rarity tiers and card art" item forward from Increment 2's
 * remaining-features list.
 */
class CardArtCatalogTest {

    @Test
    void entryForReturnsANonNullEntryForEveryRarityConstant() {
        for (Rarity rarity : Rarity.values()) {
            assertNotNull(CardArtCatalog.entryFor(rarity),
                    "every Rarity constant must have a registered CardArtCatalog entry: " + rarity);
        }
    }

    @Test
    void entryForReturnsTheDocumentedColorForEachTier() {
        assertEquals("0xb0bec5ff", CardArtCatalog.entryFor(Rarity.COMMON).color().toString());
        assertEquals("0x66bb6aff", CardArtCatalog.entryFor(Rarity.UNCOMMON).color().toString());
        assertEquals("0x42a5f5ff", CardArtCatalog.entryFor(Rarity.RARE).color().toString());
        assertEquals("0xab47bcff", CardArtCatalog.entryFor(Rarity.EPIC).color().toString());
        assertEquals("0xffa726ff", CardArtCatalog.entryFor(Rarity.LEGENDARY).color().toString());
    }

    @Test
    void entryForRejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> CardArtCatalog.entryFor(null));
    }
}
