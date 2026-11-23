package edu.utep.dustbound.model;

import edu.utep.dustbound.economy.Player;

/**
 * SDD section 3.3 - ConsumableCard. Single-use card that credits a fixed
 * amount of Scrap when activated (Contract 3.3.1). applyEffectFresh runs
 * the effect on a disposable copy so Collection's duplicate count, not
 * this object's own consumed flag, stays the source of truth for how many
 * of a template remain; see Player.useConsumable.
 */
public class ConsumableCard extends Card {

    private boolean consumed = false;
    private final int effectAmount;

    public ConsumableCard(String name, String description, Rarity rarity, int baseValue, int effectAmount) {
        super(name, description, rarity, baseValue);
        this.effectAmount = effectAmount;
    }

    /**
     * Not a numbered SDD contract but lets callers like UI effect-hint text read
     * what this template does.
     */
    public int getEffectAmount() {
        return effectAmount;
    }

    /**
     * See Card.copy(); consumed state is NOT copied, since a copy represents a
     * fresh, unused draw.
     */
    @Override
    Card copy() {
        return new ConsumableCard(getName(), getDescription(), getRarity(), getBaseValue(), effectAmount);
    }

    /**
     * Contract 3.3.1 (applyEffect, override).
     * Pre-condition: the card has not already been consumed.
     * Post-condition: effectAmount Scrap is credited to player, and the
     * card is marked consumed so it cannot be activated again.
     *
     * Bridging technique: Design by Contract. The precondition is enforced
     * with an explicit exception rather than Java's {@code assert}
     * keyword, because assertions are stripped out at runtime unless the
     * JVM is started with {@code -ea}, an {@code assert} here would
     * silently do nothing in a normal {@code java -jar ...} run, which
     * defeats the point of a contract check.
     */
    public void applyEffect(Player player) {
        if (consumed) {
            throw new IllegalStateException(
                    "Contract precondition violated: this ConsumableCard has already been consumed");
        }
        player.addScrap(effectAmount);
        consumed = true;
    }

    /**
     * Not a numbered SDD contract. See this class's Javadoc for why this
     * exists instead of callers calling applyEffect directly on a
     * Collection-owned instance: it applies this template's effect to
     * player on a disposable fresh copy, so this object's own one-shot
     * consumed flag is never touched and Collection's duplicate count
     * remains the only thing tracking "how many of this template are left
     * to use."
     */
    public void applyEffectFresh(Player player) {
        new ConsumableCard(getName(), getDescription(), getRarity(), getBaseValue(), effectAmount)
                .applyEffect(player);
    }

    /** Not a numbered SDD contract but lets tests/UI confirm a card was used up. */
    public boolean isConsumed() {
        return consumed;
    }
}
