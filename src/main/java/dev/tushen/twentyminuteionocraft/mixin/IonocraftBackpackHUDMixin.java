package dev.tushen.twentyminuteionocraft.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import dev.dubhe.anvilcraft.client.hud.IonocraftBackpackHUD;


@Mixin(IonocraftBackpackHUD.class)
public class IonocraftBackpackHUDMixin {
    @ModifyConstant(
        method = "renderBackpack",
        constant = @Constant(intValue = 16_000_000),
        remap = false
    )
    private static int modifyMaxEnergy(int originalMaxEnergy) {
        return dev.tushen.twentyminuteionocraft.TwentyMinuteIonocraft.CONFIG.maxEnergy;
    }
}
