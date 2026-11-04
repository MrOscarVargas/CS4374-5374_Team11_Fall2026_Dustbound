package edu.utep.dustbound.economy;

import java.util.List;
import edu.utep.dustbound.model.Card;
import edu.utep.dustbound.model.CardPool;

public class Player {
    private int scrap;
    private final Collection collection = new Collection();

    public Player(int startingScrap) { this.scrap = startingScrap; }
    public int getScrap() { return scrap; }
    public Collection getCollection() { return collection; }
    public List<Card> openCache(Cache cache, CardPool pool) {
        throw new UnsupportedOperationException("TODO: openCache");
    }
    public int sellDuplicate(Card card) {
        throw new UnsupportedOperationException("TODO: sellDuplicate");
    }
}
