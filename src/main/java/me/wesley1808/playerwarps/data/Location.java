package me.wesley1808.playerwarps.data;

import me.wesley1808.teleportapi.api.TeleportBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class Location {
    public ResourceKey<Level> dimension;
    public BlockPos blockPos;
    public float yaw;
    public float pitch;

    public Location(ResourceKey<Level> dim, BlockPos blockPos) {
        this(dim, blockPos, 0.0f, 0.0f);
    }

    public Location(ResourceKey<Level> dim, BlockPos blockPos, float yaw, float pitch) {
        this.dimension = dim;
        this.blockPos = blockPos;
        this.yaw = yaw;
        this.pitch = pitch;
    }

    public void teleport(TeleportBuilder builder) {
        ServerLevel level = builder.player.level().getServer().getLevel(this.dimension);
        if (level == null) {
            builder.player.sendSystemMessage(Component.literal(String.format("Invalid dimension! %s", this.dimension)).withStyle(ChatFormatting.RED));
            return;
        }

        builder.to(level, Vec3.atBottomCenterOf(this.blockPos));
        builder.rotation(this.yaw, this.pitch);
        builder.execute();
    }
}
