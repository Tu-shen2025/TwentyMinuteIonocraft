package dev.tushen.twentyminuteionocraft;

import com.mojang.logging.LogUtils;
import dev.anvilcraft.lib.v2.config.ConfigManager;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(TwentyMinuteIonocraft.MOD_ID)
public class TwentyMinuteIonocraft {
    public static final String MOD_ID = "twenty_minute_ionocraft";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final AddonConfig CONFIG = ConfigManager.register(TwentyMinuteIonocraft.MOD_ID, AddonConfig::new);

    public TwentyMinuteIonocraft(IEventBus modEventBus, ModContainer modContainer) {
    }
}
