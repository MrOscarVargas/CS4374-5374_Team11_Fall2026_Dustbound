package edu.utep.dustbound.economy;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import edu.utep.dustbound.model.Card;

/**
 * SDD section 4.3 - Collection. Tracks every Card the player owns and how
 * many duplicates of each, relying on Card.equals()/hashCode() to
 * recognize two draws of the same template. LinkedHashMap keeps a stable
 * insertion order for the console UI's numbered list.
 */
public class Collection {

    private final Map<Card, Integer> ownedCounts = new LinkedHashMap<>();

    /**
     * Contract 4.3.1 (addCard). Precondition: card is not null.
     * Postcondition: owned quantity for card is incremented by 1.
     */
    public void addCard(Card card) {
        if (card == null) {
            throw new IllegalArgumentException("Contract precondition violated: card must not be null");
        }
        ownedCounts.merge(card, 1, Integer::sum);
    }

    /**
     * Contract 4.3.2 (getCount). No precondition; returns the owned quantity for
     * card, or 0.
     */
    public int getCount(Card card) {
        return ownedCounts.getOrDefault(card, 0);
    }

    /**
     * Contract 4.3.3 (removeDuplicate). No precondition. Postcondition: if
     * getCount(card) > 1, decrements it by 1 and returns true; else no change,
     * false.
     */
    public boolean removeDuplicate(Card card) {
        int count = getCount(card);
        if (count > 1) {
            ownedCounts.put(card, count - 1);
            return true;
        }
        return false;
    }

    /**
     * Contract 4.3.4 (getUniqueCount). No precondition; returns the number of
     * distinct owned Cards. Relies on entries never sitting at a stored count of 0.
     */
    public int getUniqueCount() {
        return ownedCounts.size();
    }

    /**
     * Not a numbered SDD contract, but lets the console UI's "sell <#>" flow map an
     * index back to a Card.
     */
    public List<Card> getOwnedCards() {
        return new ArrayList<>(ownedCounts.keySet());
    }

    /**
     * Not a numbered SDD contract, for Player.useConsumable, which can spend the
     * last copy.
     * Postcondition: if getCount(card) >= 1, decrements by 1 and returns
     * true; otherwise no change, false.
     */
    public boolean removeOne(Card card) {
        int count = getCount(card);
        if (count <= 0) {
            return false;
        }
        if (count == 1) {
            ownedCounts.remove(card);
        } else {
            ownedCounts.put(card, count - 1);
        }
        return true;
    }
}
