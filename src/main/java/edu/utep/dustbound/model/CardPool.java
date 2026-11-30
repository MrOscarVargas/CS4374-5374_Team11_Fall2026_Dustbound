package edu.utep.dustbound.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * SDD section 3.5 - CardPool. Holds every Card template available in the
 * game, each with a draw weight, and performs weighted-random draws when
 * a Cache is opened.
 */
public class CardPool {

    private final List<Card> templates = new ArrayList<>();
    private final List<Double> weights = new ArrayList<>();
    private final Random random = new Random();

    /**
     * Not a numbered contract but lets callers like Cache.open check the
     * precondition below.
     */
    public boolean isEmpty() {
        return templates.isEmpty();
    }

    /**
     * Contract 3.5.2 (addCardTemplate).
     * Pre-condition: template is not null and weight > 0.
     * Post-condition: template is added to the pool and becomes available
     * for drawCard() with the given weight.
     */
    public void addCardTemplate(Card template, double weight) {
        if (template == null) {
            throw new IllegalArgumentException("Contract precondition violated: template must not be null");
        }
        if (!(weight > 0)) {
            throw new IllegalArgumentException("Contract precondition violated: weight must be > 0, got " + weight);
        }
        templates.add(template);
        weights.add(weight);
    }

    /**
     * Contract 3.5.1 (drawCard).
     * Pre-condition: the pool contains at least one registered template.
     * Post-condition: returns a new Card instance (via template.copy())
     * chosen by cumulative-weight selection, the template list is unchanged.
     */
    public Card drawCard() {
        if (isEmpty()) {
            throw new IllegalStateException(
                    "Contract precondition violated: drawCard() called with no registered templates");
        }
        double totalWeight = 0.0;
        for (double w : weights) {
            totalWeight += w;
        }
        double roll = random.nextDouble() * totalWeight;
        double cumulative = 0.0;
        for (int i = 0; i < templates.size(); i++) {
            cumulative += weights.get(i);
            if (roll < cumulative) {
                return templates.get(i).copy();
            }
        }
        /** Floating-point rounding fallback, in case roll < cumulative never trips. */
        return templates.get(templates.size() - 1).copy();
    }
}
