package dev.tushen.twentyminuteionocraft.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import dev.dubhe.anvilcraft.client.renderer.item.decoration.IonocraftBackpackDecoration;

@Mixin(IonocraftBackpackDecoration.class)
public class IonocraftBackpackDecorationMixin {
    @ModifyConstant(
        method = "render",
        constant = @Constant(intValue = 16_000_000),
        remap = false
    )
    private static int modifyMaxEnergy(int originalMaxEnergy) {
        return dev.tushen.twentyminuteionocraft.TwentyMinuteIonocraft.CONFIG.maxEnergy;
    }
}
