package edu.utep.dustbound.actions;

import java.util.List;

import edu.utep.dustbound.economy.Cache;
import edu.utep.dustbound.economy.Player;
import edu.utep.dustbound.model.CardPool;
import edu.utep.dustbound.ui.CacheOpenerUI;

/**
 * Bundles a GameAction's dependencies into one object instead of each
 * GameAction.execute(...) taking five separate parameters. */
public record GameActionContext(CardPool pool, List<Cache> shop, Player player, CacheOpenerUI ui, String[] args) {
}
