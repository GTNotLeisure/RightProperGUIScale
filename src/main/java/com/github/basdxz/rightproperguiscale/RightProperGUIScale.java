package com.github.basdxz.rightproperguiscale;

import static com.github.basdxz.rightproperguiscale.Tags.CLIENT_PROXY_PATH;
import static com.github.basdxz.rightproperguiscale.Tags.DEPENDENCIES;
import static com.github.basdxz.rightproperguiscale.Tags.GUI_FACTORY_PATH;
import static com.github.basdxz.rightproperguiscale.Tags.MINECRAFT_VERSION;
import static com.github.basdxz.rightproperguiscale.Tags.MODID;
import static com.github.basdxz.rightproperguiscale.Tags.MODNAME;
import static com.github.basdxz.rightproperguiscale.Tags.SERVER_PROXY_PATH;
import static com.github.basdxz.rightproperguiscale.Tags.VERSION;

import com.github.basdxz.rightproperguiscale.proxy.CommonProxy;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

@Mod(
    modid = MODID,
    version = VERSION,
    name = MODNAME,
    acceptedMinecraftVersions = MINECRAFT_VERSION,
    guiFactory = GUI_FACTORY_PATH,
    dependencies = DEPENDENCIES,
    acceptableRemoteVersions = "*")
public class RightProperGUIScale {

    @SidedProxy(clientSide = CLIENT_PROXY_PATH, serverSide = SERVER_PROXY_PATH)
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        proxy.preInit(event);
    }
}
