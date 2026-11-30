package edu.utep.dustbound.model;

/**
 * Card rarity tiers, per SDD Contract 3.2.2 (Card.getRarity). EPIC was
 * added for Project Part 3, pulling forward the "more rarity tiers" item
 * from the SDD's Increment 2 remaining-features list. Tt sits between
 * RARE and LEGENDARY. See CardArtCatalog (ui.fx) for the tier's
 * presentation, every Rarity constant added here must
 * also get an entry there, or CardArtCatalog.entryFor throws instead of
 * silently falling back.
 */
public enum Rarity {
    COMMON, UNCOMMON, RARE, EPIC, LEGENDARY
}
