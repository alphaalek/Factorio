package dk.superawesome.factorio.util;

import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.regions.RegionQuery;
import dk.superawesome.factorio.mechanics.Mechanic;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public class WorldGuard {

    public static boolean canBuild(Player player, Location loc) {
        LocalPlayer lp = WorldGuardPlugin.inst().wrapPlayer(player);
        com.sk89q.worldguard.WorldGuard wg = com.sk89q.worldguard.WorldGuard.getInstance();
        if (wg.getPlatform().getSessionManager().hasBypass(lp, lp.getWorld())) {
            return true;
        }

        RegionQuery query = wg.getPlatform().getRegionContainer().createQuery();
        return query.testBuild(BukkitAdapter.adapt(loc), lp, Flags.BUILD);
    }

    public static boolean canManage(Player player, Mechanic<?> mechanic, int managementAccess) {
        if (Bukkit.getPluginManager().getPlugin("WorldGuard") != null) {
            try {
                return canBuild(player, mechanic.getLocation());
            } catch (Throwable ex) {
                // fall back to management
            }
        }
        return mechanic.getManagement().hasAccess(player, managementAccess);
    }
}
