package dev.tushen.twentyminuteionocraft.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import dev.dubhe.anvilcraft.init.item.tabs.DisplayItemsGenerator;
import org.spongepowered.asm.mixin.injection.Constant;

@Mixin(DisplayItemsGenerator.class)
public class DisplayItemsGeneratorMixin {
    @ModifyConstant(
        method = "ionoCraftBackpack",
        constant = @Constant(intValue = 16_000_000),
        remap = false
    )
    private static int modifyMaxEnergy(int originalMaxEnergy) {
        return dev.tushen.twentyminuteionocraft.TwentyMinuteIonocraft.CONFIG.maxEnergy;
    }
}
