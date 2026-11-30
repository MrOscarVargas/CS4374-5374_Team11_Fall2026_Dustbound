package edu.utep.dustbound.economy;

import java.util.ArrayList;
import java.util.List;

import edu.utep.dustbound.model.Card;
import edu.utep.dustbound.model.CardPool;

/**
 * SDD section 4.2 - Cache. A purchasable pack with a fixed Scrap price and
 * a fixed number of Cards per open, drawn from a CardPool when opened.
 * Has no knowledge of Scrap balances; Player checks and spends Scrap
 * before calling open().
 */
public class Cache {

    private final int price;
    private final int cardsPerCache;

    public Cache(int price, int cardsPerCache) {
        this.price = price;
        this.cardsPerCache = cardsPerCache;
    }

    /** Contract 4.2.2: no precondition; returns the stored price, no state change. */
    public int getPrice() {
        return price;
    }

    /** Not a numbered SDD contract, but needed to implement open() below. */
    public int getCardsPerCache() {
        return cardsPerCache;
    }

    /**
     * Contract 4.2.1 (open). Precondition: pool is not null and non-empty.
     * Postcondition: returns cardsPerCache Cards drawn via pool.drawCard().
     */
    public List<Card> open(CardPool pool) {
        if (pool == null) {
            throw new IllegalArgumentException("Contract precondition violated: pool must not be null");
        }
        if (pool.isEmpty()) {
            throw new IllegalStateException(
                "Contract precondition violated: pool has no registered templates");
        }
        List<Card> drawn = new ArrayList<>(cardsPerCache);
        for (int i = 0; i < cardsPerCache; i++) {
            drawn.add(pool.drawCard());
        }
        return drawn;
    }
}
