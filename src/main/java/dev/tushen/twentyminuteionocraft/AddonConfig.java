package dev.tushen.twentyminuteionocraft;

import dev.anvilcraft.lib.v2.config.BoundedDiscrete;
import dev.anvilcraft.lib.v2.config.Comment;
import dev.anvilcraft.lib.v2.config.Config;
import net.neoforged.fml.config.ModConfig;

@Config(name = TwentyMinuteIonocraft.MOD_ID, type = ModConfig.Type.SERVER)
public class AddonConfig {
    @Comment("Maximum energy capacity of the Ionocraft Backpack.")
    @BoundedDiscrete(min = 1, max = 1_000_000_000)
    public int maxEnergy = 120_000_000;
    @Comment("Energy consumption per tick while flying.")
    @BoundedDiscrete(min = 1, max = 1_000_000_000)
    public int flightConsumption = 5000;
}
