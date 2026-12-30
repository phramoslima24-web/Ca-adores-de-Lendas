package br.com.cacadoresdelendas;
import br.com.cacadoresdelendas.registry.ModItems;
import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
@Mod(CacadoresDeLendas.MOD_ID)
public class CacadoresDeLendas {
    public static final String MOD_ID = "cacadoresdelendas";
    public static final Logger LOGGER = LogUtils.getLogger();
    public CacadoresDeLendas() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.register(modEventBus);
        LOGGER.info("Caçadores de Lendas carregado!");
    }
}
