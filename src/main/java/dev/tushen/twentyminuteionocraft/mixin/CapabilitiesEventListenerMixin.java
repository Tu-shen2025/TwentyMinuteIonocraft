package dev.tushen.twentyminuteionocraft.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

import dev.dubhe.anvilcraft.event.CapabilitiesEventListener;

@Mixin(CapabilitiesEventListener.class)
public class CapabilitiesEventListenerMixin {
    @ModifyConstant(
        method = "lambda$registerCapabilities$26",
        constant = @Constant(intValue = 16_000_000),
        remap = false
    )
    private static int modifyMaxEnergy(int originalMaxEnergy) {
        return dev.tushen.twentyminuteionocraft.TwentyMinuteIonocraft.CONFIG.maxEnergy;
    }
}
