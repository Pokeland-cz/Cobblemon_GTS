package org.pokesplash.gts.fabric.permission;

import me.lucko.fabric.api.permissions.v0.Options;
import me.lucko.fabric.api.permissions.v0.Permissions;
import net.minecraft.server.level.ServerPlayer;
import org.pokesplash.gts.permission.GtsPermission;
import org.pokesplash.gts.permission.PermissionProvider;

public class FabricPermissions extends PermissionProvider {
    @Override
    public boolean hasPermission(ServerPlayer player, String base) {
        GtsPermission permission = super.getPermission(base);
        return Permissions.check(player, permission.getNode(), permission.getLevel());
    }

    @Override
    public int getMaxListings(ServerPlayer player) {
        // A missing or non-numeric value falls back to the config.
        return Options.get(player, MAX_LISTINGS_META, Integer::parseInt)
                .orElseGet(() -> super.getMaxListings(player));
    }
}
