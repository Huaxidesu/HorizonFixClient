package dev.dsmnh.horizon.client;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

/**
 * HorizonFixClient：只包含客户端渲染修复，不注册任何服务端事件、命令或网络通道。
 */
@Mod(
        modid = "horizonfixclient",
        name = "Horizon Fix Client",
        version = "@VERSION@",
        acceptableRemoteVersions = "*",
        dependencies = "after:RandomThings"
)
public class HorizonFixClient {

    public static final String MODID = "horizonfixclient";
    public static final String VERSION = "@VERSION@";
    private static final Logger LOG = LogManager.getLogger("HorizonFixClient");

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        LOG.info("[HorizonFixClient] 已启用 RandomThings 能量分配器渲染防护");
    }
}
