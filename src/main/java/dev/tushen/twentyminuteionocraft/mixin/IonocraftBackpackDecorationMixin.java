package dev.tushen.twentyminuteionocraft.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import dev.dubhe.anvilcraft.client.renderer.item.decoration.IonocraftBackpackDecoration;

@Mixin(IonocraftBackpackDecoration.class)
public class IonocraftBackpackDecorationMixin {
    @ModifyConstant(
        method = "render",
        constant = @Constant(floatValue = 16_000_000.0f),
        remap = false
    )
    private static float modifyMaxEnergy(float originalMaxEnergy) {
        return (float) dev.tushen.twentyminuteionocraft.TwentyMinuteIonocraft.CONFIG.maxEnergy;
    }
}
