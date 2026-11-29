package edu.utep.dustbound.ui.fx;

import java.util.EnumMap;
import java.util.Map;

import javafx.scene.paint.Color;

import edu.utep.dustbound.model.Rarity;

/**
 * Registry mapping each Rarity tier to its presentation.
 * Before this class existed, the rarity-to-color mapping lived as a
 * switch expression inline in PixelIcons.colorFor.
 */
final class CardArtCatalog {

    /** A tier's presentation. Just a border color for now. */
    record Entry(Color color) {
    }

    private static final Map<Rarity, Entry> ENTRIES = new EnumMap<>(Rarity.class);

    static {
        ENTRIES.put(Rarity.COMMON, new Entry(Color.web("#B0BEC5")));
        ENTRIES.put(Rarity.UNCOMMON, new Entry(Color.web("#66BB6A")));
        ENTRIES.put(Rarity.RARE, new Entry(Color.web("#42A5F5")));
        ENTRIES.put(Rarity.EPIC, new Entry(Color.web("#AB47BC")));
        ENTRIES.put(Rarity.LEGENDARY, new Entry(Color.web("#FFA726")));
    }

    private CardArtCatalog() {
    }

    /**
     * Contract:
     * Precondition: rarity must not be null, throws IllegalArgumentException
     * otherwise.
     * Postcondition: returns a non-null Entry. Every Rarity constant is
     * registered in the static block above, if a future tier is added to
     * Rarity without a matching entry here, this throws
     * IllegalStateException rather than returning a default
     * color.
     */
    static Entry entryFor(Rarity rarity) {
        if (rarity == null) {
            throw new IllegalArgumentException("rarity must not be null");
        }
        Entry entry = ENTRIES.get(rarity);
        if (entry == null) {
            throw new IllegalStateException("No CardArtCatalog entry registered for rarity " + rarity);
        }
        return entry;
    }
}
