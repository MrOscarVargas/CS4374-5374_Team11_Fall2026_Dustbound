package edu.utep.dustbound.economy;

import java.util.List;
import edu.utep.dustbound.model.Card;
import edu.utep.dustbound.model.CardPool;

public class Cache {
    private final int price;
    private final int cardsPerCache;

    public Cache(int price, int cardsPerCache) {
        this.price = price;
        this.cardsPerCache = cardsPerCache;
    }
    public int getPrice() { return price; }
    public int getCardsPerCache() { return cardsPerCache; }
    public List<Card> open(CardPool pool) { throw new UnsupportedOperationException("TODO: open"); }
}
