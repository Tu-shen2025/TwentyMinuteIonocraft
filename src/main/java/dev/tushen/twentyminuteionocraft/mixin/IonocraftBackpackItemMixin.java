package dev.tushen.twentyminuteionocraft.mixin;

import dev.dubhe.anvilcraft.item.IonocraftBackpackItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(IonocraftBackpackItem.class)
public class IonocraftBackpackItemMixin {
    @ModifyConstant(
        method = "getEnergyStored",
        constant = @Constant(intValue = 16_000_000)
    )
    private static int coverMaxEnergy(int originalMaxEnergy) {
        return 120_000_000;
    }
}
