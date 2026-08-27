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
        constant = @Constant(intValue = 16_000_000),
        remap = false
    )
    private static int modifyMaxEnergy(int originalMaxEnergy) {
        return TwentyMinuteIonocraft.CONFIG.maxEnergy;
    }

    @ModifyConstant(
        method = {"getFlightTime", "appendHoverText"},
        constant = @Constant(intValue = 5000),
        remap = false
    )
    private static int modifyFlightConsumption(int originalFlightConsumption) {
        return TwentyMinuteIonocraft.CONFIG.flightConsumption;
    }

    @ModifyConstant(
        method = "playerTick",
        constant = @Constant(intValue = -5000),
        remap = false
    )
    private static int modifyFlightConsumptionNegative(int originalFlightConsumption) {
        return -TwentyMinuteIonocraft.CONFIG.flightConsumption;
    }
}