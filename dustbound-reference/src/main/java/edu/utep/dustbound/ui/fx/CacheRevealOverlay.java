package edu.utep.dustbound.ui.fx;

import javafx.animation.FadeTransition;
import javafx.animation.Interpolator;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

/**
 * Owns the "animated Cache-reveal screen" item from the SDD's Increment 2
 * remaining-features list, pulled forward for Project Part 3: Split out of
 * FxCacheOpenerUI into its own class, rather than
 * left as a couple of private methods on that already-large class, so
 * the reveal sequence is a separate, independently named unit, the same
 * motivation as the GameLoop Command-pattern refactor earlier this
 * sprint (SDD/report sections c-d): pull a distinct responsibility out
 * instead of letting one class keep absorbing new behavior.
 *
 * This replaces the plain fade+scale "dealIn" FxCacheOpenerUI used
 * before Part 3.
 */
final class CacheRevealOverlay {

    private CacheRevealOverlay() {
    }

    /**
     * Contract: cacheTile must not be null - throws IllegalArgumentException
     * otherwise. Plays a short shake on the clicked Cache tile.
     */
    static void shake(VBox cacheTile) {
        if (cacheTile == null) {
            throw new IllegalArgumentException("cacheTile must not be null");
        }
        TranslateTransition shake = new TranslateTransition(Duration.millis(55), cacheTile);
        shake.setByX(6);
        shake.setCycleCount(6);
        shake.setAutoReverse(true);
        shake.play();
    }

    /**
     * Contract: tile must not be null and index must be >= 0 - throws
     * IllegalArgumentException otherwise. Flips the given card tile into
     * view: squashed to a thin vertical edge and invisible, then
     * expanding back out to full size while fading in, delayed by
     * {@code index * 160ms} so a multi-card draw reveals one card at a
     * time in draw order rather than all at once.
     */
    static void flipReveal(VBox tile, int index) {
        if (tile == null) {
            throw new IllegalArgumentException("tile must not be null");
        }
        if (index < 0) {
            throw new IllegalArgumentException("index must be >= 0, was " + index);
        }

        tile.setOpacity(0);
        tile.setScaleX(0.05);
        tile.setScaleY(0.6);

        Duration delay = Duration.millis(index * 160);

        FadeTransition fade = new FadeTransition(Duration.millis(220), tile);
        fade.setToValue(1);
        fade.setDelay(delay);
        fade.play();

        ScaleTransition flip = new ScaleTransition(Duration.millis(320), tile);
        flip.setToX(1);
        flip.setToY(1);
        flip.setDelay(delay);
        flip.setInterpolator(Interpolator.EASE_OUT);
        flip.play();
    }
}
