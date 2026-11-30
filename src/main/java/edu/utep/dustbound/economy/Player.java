package edu.utep.dustbound.economy;

import java.util.List;

import edu.utep.dustbound.model.Card;
import edu.utep.dustbound.model.CardPool;
import edu.utep.dustbound.model.ConsumableCard;

/**
 * SDD section 4.4 - Player. Tracks the player's current Scrap balance and
 * owned Collection; purchases and opens Caches, and sells duplicate Cards
 * back for Scrap.
 */
public class Player {

    /** Contract 4.4.2 names no fraction for sellDuplicate, team decision: half. */
    private static final double SELL_BACK_FRACTION = 0.5;

    private int scrap;
    private final Collection collection = new Collection();

    public Player(int startingScrap) {
        this.scrap = startingScrap;
    }

    /** Not a numbered SDD contract, but needed to implement/test this class. */
    public int getScrap() {
        return scrap;
    }

    /** Not a numbered SDD contract, but needed to implement/test this class. */
    public Collection getCollection() {
        return collection;
    }

    /**
     * Not a numbered SDD contract but lets ConsumableCard.applyEffect credit the
     * player.
     */
    public void addScrap(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Contract precondition violated: amount must be >= 0, got " + amount);
        }
        scrap += amount;
    }

    /**
     * Contract 4.4.1 (openCache): Pseudocode Programming Process
     * worked example (SDD 1.6.3).
     * Precondition: scrapBalance >= cache.getPrice(), else throws
     * InsufficientScrapException. Postcondition: scrapBalance -= price;
     * drawn Cards are added to collection and returned.
     */
    public List<Card> openCache(Cache cache, CardPool pool) {
        /** if scrapBalance < cache.getPrice(): throw InsufficientScrapException */
        int price = cache.getPrice();
        if (scrap < price) {
            throw new InsufficientScrapException(
                    "Cannot open cache: have " + scrap + " Scrap, need " + price);
        }
        /** drawnCards = cache.open(pool) */
        List<Card> drawn = cache.open(pool);
        /** scrapBalance -= cache.getPrice() */
        scrap -= price;
        /** for each card in drawnCards: collection.addCard(card) */
        for (Card card : drawn) {
            collection.addCard(card);
        }
        /** return drawnCards */
        return drawn;
    }

    /**
     * Not a numbered SDD contract but lets a UI trigger a ConsumableCard's effect.
     * If card is not an owned ConsumableCard, nothing happens. Otherwise its
     * effect is applied via applyEffectFresh, one copy is removed, and true is
     * returned.
     */
    public boolean useConsumable(Card card) {
        if (!(card instanceof ConsumableCard consumable)) {
            return false;
        }
        if (collection.getCount(card) < 1) {
            return false;
        }
        consumable.applyEffectFresh(this);
        collection.removeOne(card);
        return true;
    }

    /**
     * Contract 4.4.2 (sellDuplicate). No precondition. If
     * collection.removeDuplicate(card) succeeds, credits a fraction of
     * card.getBaseValue() and returns it, otherwise no change, returns 0.
     */
    public int sellDuplicate(Card card) {
        if (collection.removeDuplicate(card)) {
            int credited = (int) Math.floor(card.getBaseValue() * SELL_BACK_FRACTION);
            scrap += credited;
            return credited;
        }
        return 0;
    }
}
