package fr.madu59.fastershadowmapper.client;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(FasterShadowMapper.MOD_ID)
public class FasterShadowMapper {
    public static final String MOD_ID = "fastershadowmapper";

    // This logger is used to write text to the console and the log file.
    // It is considered best practice to use your mod id as the logger's name.
    // That way, it's clear which mod wrote info, warnings, and errors.
    public static final Logger LOGGER = LogUtils.getLogger();

    public FasterShadowMapper(FMLJavaModLoadingContext context) {

    }
}