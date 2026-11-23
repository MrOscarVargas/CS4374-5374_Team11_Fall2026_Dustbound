package edu.utep.dustbound;

import java.util.List;

import edu.utep.dustbound.economy.Cache;
import edu.utep.dustbound.model.CardPool;
import edu.utep.dustbound.model.ConsumableCard;
import edu.utep.dustbound.model.Rarity;
import edu.utep.dustbound.model.ToolCard;

/**
 * Made-up starter content so the console loop
 * has something to actually do.
 */
public final class StarterContent {

    private StarterContent() {
    }

    public static CardPool buildPool() {
        CardPool pool = new CardPool();
        pool.addCardTemplate(new ConsumableCard("Medkit", "Restores supplies", Rarity.COMMON, 10, 20), 50);
        pool.addCardTemplate(new ConsumableCard("Pocket Generator", "Hums with stored charge", Rarity.UNCOMMON, 22, 35),
                28);
        pool.addCardTemplate(new ConsumableCard("Lucky Charm", "A strange glowing trinket", Rarity.RARE, 40, 50), 15);
        /**
         * EPIC: new for Project Part 3, pulling the "more rarity tiers and card art"
         */
        pool.addCardTemplate(new ConsumableCard("Vault Key", "Unlocks something, eventually", Rarity.EPIC, 60, 85), 8);
        pool.addCardTemplate(
                new ConsumableCard("Elixir of Fortune", "Said to turn the tide of any dig", Rarity.LEGENDARY, 80, 120),
                4);
        pool.addCardTemplate(new ToolCard("Rusty Pick", "An old mining tool", Rarity.COMMON, 10, 3, 100), 50);
        pool.addCardTemplate(new ToolCard("Mining Drill", "A sturdy powered drill", Rarity.UNCOMMON, 25, 8, 150), 30);
        pool.addCardTemplate(new ToolCard("Signal Beacon", "Pulls salvage toward it", Rarity.RARE, 45, 11, 130), 14);
        pool.addCardTemplate(new ToolCard("Prismatic Drill", "Refracts light as it cuts", Rarity.EPIC, 65, 14, 180), 8);
        pool.addCardTemplate(
                new ToolCard("Diamond Drill", "Cuts through anything, barely dulls", Rarity.LEGENDARY, 90, 18, 220), 4);
        return pool;
    }

    public static List<Cache> buildShop() {
        return List.of(
                new Cache(50, 3),
                new Cache(120, 5),
                new Cache(220, 8));
    }
}
