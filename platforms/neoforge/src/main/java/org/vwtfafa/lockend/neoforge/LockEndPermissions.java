package org.vwtfafa.lockend.neoforge;

import com.mojang.authlib.GameProfile;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.Permissions;
import net.neoforged.neoforge.server.permission.PermissionAPI;
import net.neoforged.neoforge.server.permission.events.PermissionGatherEvent;
import net.neoforged.neoforge.server.permission.nodes.PermissionNode;
import net.neoforged.neoforge.server.permission.nodes.PermissionTypes;

import java.util.function.Predicate;

/**
 * Named NeoForge permission nodes for the {@code /endlock} command tree,
 * registered through {@link PermissionGatherEvent.Nodes} under mod id
 * {@code lockend}. Defaults grant the node when the player has the vanilla
 * admin command permission ({@link Permissions#COMMANDS_ADMIN}, the
 * {@code Commands.LEVEL_ADMINS} op fallback). The check resolves the player
 * that actually issued the command, so {@code execute as} cannot lend a
 * substituted player's grant to a different executor. Non-player sources
 * must hold the vanilla admin command permission.
 */
final class LockEndPermissions {

    private static final String MOD_ID = "lockend";

    static final PermissionNode<Boolean> ADMIN = booleanNode(
            "admin",
            "EndLock admin",
            "Lock, unlock, reason, schedule, evacuate, cancel, pause and resume");
    static final PermissionNode<Boolean> RELOAD = booleanNode(
            "reload",
            "EndLock reload",
            "Reload EndLock configuration");
    static final PermissionNode<Boolean> TOGGLE = booleanNode(
            "toggle",
            "EndLock toggle schedule",
            "Schedule lock/unlock with lockin, unlockin, lockat and unlockat");
    static final PermissionNode<Boolean> HISTORY = booleanNode(
            "history",
            "EndLock history",
            "View and export EndLock history");
    static final PermissionNode<Boolean> UNDO = booleanNode(
            "undo",
            "EndLock undo",
            "Undo the last EndLock state change");
    static final PermissionNode<Boolean> WHITELIST_BYPASS = booleanNode(
            "whitelist.bypass",
            "EndLock whitelist bypass",
            "Bypass the End lock without op (entry and evacuation exclude-bypass)");

    private LockEndPermissions() {
    }

    /**
     * Registers every EndLock permission node. Must run on
     * {@link PermissionGatherEvent.Nodes}.
     *
     * @param event the gather-nodes event
     */
    static void registerNodes(PermissionGatherEvent.Nodes event) {
        event.addNodes(ADMIN, RELOAD, TOGGLE, HISTORY, UNDO, WHITELIST_BYPASS);
    }

    /**
     * Command predicate: resolves the player that actually issued the command
     * and queries the EndLock node for that executor. {@code execute as} swaps
     * only the source entity and keeps the original
     * {@link net.minecraft.commands.CommandSource}, so
     * {@link CommandSourceStack#getSourceProfile()} still identifies the
     * caller. Non-player sources (console, command blocks) must hold the
     * vanilla admin command permission.
     *
     * @param node the boolean permission node to require
     * @return a Brigadier requirement predicate
     */
    static Predicate<CommandSourceStack> requires(PermissionNode<Boolean> node) {
        return source -> {
            ServerPlayer executor = executorOf(source);
            if (executor != null) {
                return Boolean.TRUE.equals(PermissionAPI.getPermission(executor, node));
            }
            return source.permissions().hasPermission(Permissions.COMMANDS_ADMIN);
        };
    }

    /**
     * @param source the command source whose original executor is wanted
     * @return the online player that issued the command, or {@code null} for
     *         non-player sources and offline executors
     */
    private static ServerPlayer executorOf(CommandSourceStack source) {
        return source.getSourceProfile()
                .map(GameProfile::id)
                .map(uuid -> source.getServer().getPlayerList().getPlayer(uuid))
                .orElse(null);
    }

    private static PermissionNode<Boolean> booleanNode(
            String name, String readableName, String description) {
        return new PermissionNode<>(
                MOD_ID,
                name,
                PermissionTypes.BOOLEAN,
                (player, playerUuid, contexts) -> player != null
                        && player.permissions().hasPermission(Permissions.COMMANDS_ADMIN))
                .setInformation(Component.literal(readableName), Component.literal(description));
    }
}
