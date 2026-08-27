package dev.tushen.twentyminuteionocraft.mixin;

import dev.dubhe.anvilcraft.item.IonocraftBackpackItem;

import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import dev.tushen.twentyminuteionocraft.TwentyMinuteIonocraft;

@Mixin(IonocraftBackpackItem.class)
public class IonocraftBackpackItemMixin {
    @ModifyConstant(
        method = {"getEnergyStored", "preventEnergyOverflow", "addEnergy", "refreshPower"},
        constant = @Constant(intValue = 16_000_000)
    )
    private static int modifyMaxEnergy(int originalMaxEnergy) {
        return TwentyMinuteIonocraft.CONFIG.maxEnergy;
    }

    @ModifyConstant(
        method = {"getFlightTime", "appendHoverText"},
        constant = @Constant(intValue = 5000)
    )
    private static int modifyFlightConsumption(int originalFlightConsumption) {
        return TwentyMinuteIonocraft.CONFIG.flightConsumption;
    }

    @ModifyConstant(
        method = "playerTick",
        constant = @Constant(intValue = -5000)
    )
    private static int modifyFlightConsumptionNegative(int originalFlightConsumption) {
        return -TwentyMinuteIonocraft.CONFIG.flightConsumption;
    }

    @Dynamic(mixin = dev.dubhe.anvilcraft.mixin.ServerPlayerMixin.class)
    @Mixin(ServerPlayer.class)
    @ModifyConstant(
        method = "anvilcraft$gridTick",
        constant = @Constant(intValue = 16_000_000),
        remap = false
    )
    private static int ServerPlayerIonocraftMixin(int originalMaxEnergy) {
        return TwentyMinuteIonocraft.CONFIG.maxEnergy;
    }

    @Dynamic(mixin = dev.dubhe.anvilcraft.mixin.ServerPlayerMixin.class)
    @Mixin(ServerPlayer.class)
    @ModifyConstant(
        method = "anvilcraft$gridTick",
        constant = @Constant(intValue = 5000),
        remap = false
    )
    private static int ServerPlayerFlightConsumptionMixin(int originalFlightConsumption) {
        return TwentyMinuteIonocraft.CONFIG.flightConsumption;
    }
}
