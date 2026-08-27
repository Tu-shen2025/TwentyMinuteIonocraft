package dev.tushen.twentyminuteionocraft.mixin;

import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import net.minecraft.server.level.ServerPlayer;


import dev.tushen.twentyminuteionocraft.TwentyMinuteIonocraft;

@Mixin(value = ServerPlayer.class, priority = 1100)
public class ServerPlayerIonocraftMixin {
    @Dynamic(mixin = dev.dubhe.anvilcraft.mixin.ServerPlayerMixin.class)
    @ModifyConstant(
        method = "anvilcraft$gridTick",
        constant = @Constant(intValue = 16_000_000),
        remap = false
    )
    private static int ServerPlayerIonocraftMixin(int originalMaxEnergy) {
        return TwentyMinuteIonocraft.CONFIG.maxEnergy;
    }

    @Dynamic(mixin = dev.dubhe.anvilcraft.mixin.ServerPlayerMixin.class)
    @ModifyConstant(
        method = "anvilcraft$gridTick",
        constant = @Constant(intValue = 5000),
        remap = false
    )
    private static int ServerPlayerFlightConsumptionMixin(int originalFlightConsumption) {
        return TwentyMinuteIonocraft.CONFIG.flightConsumption;
    }
}
