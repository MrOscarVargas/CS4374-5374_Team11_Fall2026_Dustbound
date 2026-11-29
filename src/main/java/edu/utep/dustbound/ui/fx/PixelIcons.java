package edu.utep.dustbound.ui.fx;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import edu.utep.dustbound.model.Card;
import edu.utep.dustbound.model.ConsumableCard;
import edu.utep.dustbound.model.Rarity;
import edu.utep.dustbound.model.ToolCard;

/** 8x8 pixel-art icons. */
final class PixelIcons {

    private PixelIcons() {
    }

    // 1 = draw a pixel, 0 = let the badge's background color show through.
    private static final int[][] HEART = {
            { 0, 1, 1, 0, 0, 1, 1, 0 },
            { 1, 1, 1, 1, 1, 1, 1, 1 },
            { 1, 1, 1, 1, 1, 1, 1, 1 },
            { 1, 1, 1, 1, 1, 1, 1, 1 },
            { 0, 1, 1, 1, 1, 1, 1, 0 },
            { 0, 0, 1, 1, 1, 1, 0, 0 },
            { 0, 0, 0, 1, 1, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0 },
    };

    private static final int[][] CROSSED_TOOLS = {
            { 1, 0, 0, 0, 0, 0, 0, 1 },
            { 0, 1, 0, 0, 0, 0, 1, 0 },
            { 0, 0, 1, 0, 0, 1, 0, 0 },
            { 0, 0, 0, 1, 1, 0, 0, 0 },
            { 0, 0, 0, 1, 1, 0, 0, 0 },
            { 0, 0, 1, 0, 0, 1, 0, 0 },
            { 0, 1, 0, 0, 0, 0, 1, 0 },
            { 1, 0, 0, 0, 0, 0, 0, 1 },
    };

    /** EPIC-rarity cards with new card art. */
    private static final int[][] GEM = {
            { 0, 0, 0, 1, 1, 0, 0, 0 },
            { 0, 0, 1, 1, 1, 1, 0, 0 },
            { 0, 1, 1, 1, 1, 1, 1, 0 },
            { 1, 1, 1, 1, 1, 1, 1, 1 },
            { 0, 1, 1, 1, 1, 1, 1, 0 },
            { 0, 0, 1, 1, 1, 1, 0, 0 },
            { 0, 0, 0, 1, 1, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0 },
    };

    /** Used for the Cache shop buttons. */
    static final int[][] CACHE_BOX = {
            { 1, 1, 1, 1, 1, 1, 1, 1 },
            { 1, 0, 0, 0, 0, 0, 0, 1 },
            { 1, 1, 1, 1, 1, 1, 1, 1 },
            { 1, 0, 0, 1, 1, 0, 0, 1 },
            { 1, 0, 0, 1, 1, 0, 0, 1 },
            { 1, 0, 0, 0, 0, 0, 0, 1 },
            { 1, 0, 0, 0, 0, 0, 0, 1 },
            { 1, 1, 1, 1, 1, 1, 1, 1 },
    };

    /** Picks an icon pattern based on the Card's runtime type. */
    static int[][] iconFor(Card card) {
        if (card.getRarity() == Rarity.EPIC) {
            return GEM;
        }
        if (card instanceof ConsumableCard) {
            return HEART;
        }
        if (card instanceof ToolCard) {
            return CROSSED_TOOLS;
        }
        return CACHE_BOX;
    }

    static Color colorFor(Rarity rarity) {
        return CardArtCatalog.entryFor(rarity).color();
    }

    /** Renders a square badge of a rounded, colored background. */
    static Canvas render(int[][] pattern, Color background, double size) {
        return render(pattern, background, size, false);
    }

    /**
     * Same as the three-arg render, but when {@code legendary} is true also stamps
     * a small gold sparkle in the top-right corner.
     */
    static Canvas render(int[][] pattern, Color background, double size, boolean legendary) {
        Canvas canvas = new Canvas(size, size);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        gc.setFill(background);
        gc.fillRoundRect(0, 0, size, size, size * 0.15, size * 0.15);

        int rows = pattern.length;
        int cols = pattern[0].length;
        double margin = size * 0.12;
        double cell = (size - margin * 2) / cols;

        gc.setFill(Color.web("#212121"));
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (pattern[r][c] == 1) {
                    gc.fillRect(margin + c * cell, margin + r * cell, cell, cell);
                }
            }
        }

        if (legendary) {
            drawSparkle(gc, size);
        }
        return canvas;
    }

    /** A small four-point sparkle in the badge's top-right corner. */
    private static void drawSparkle(GraphicsContext gc, double size) {
        double s = size * 0.22;
        double cx = size * 0.84;
        double cy = size * 0.18;

        gc.setFill(Color.web("#FFF4C2"));
        gc.fillRect(cx - s * 0.12, cy - s * 0.5, s * 0.24, s);
        gc.fillRect(cx - s * 0.5, cy - s * 0.12, s, s * 0.24);
    }
}
