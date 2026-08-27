package dev.tushen.twentyminuteionocraft.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(IonocraftBackpackDecorationMixin.class)
public class IonocraftBackpackDecorationMixin {
    @ModifyConstant(
        method = "render",
        constant = @Constant(intValue = 16_000_000)
    )
    private static int modifyMaxEnergy(int originalMaxEnergy) {
        return dev.tushen.twentyminuteionocraft.TwentyMinuteIonocraft.CONFIG.maxEnergy;
    }
}
