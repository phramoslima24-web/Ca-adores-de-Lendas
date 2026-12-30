package br.com.cacadoresdelendas.registry;

import br.com.cacadoresdelendas.CacadoresDeLendas;
import br.com.cacadoresdelendas.item.InvestigationToolItem;
import br.com.cacadoresdelendas.item.InvestigationToolItem.Mode;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    private ModItems() {}
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, CacadoresDeLendas.MOD_ID);

    public static final RegistryObject<Item> CAMERA = ITEMS.register("camera", () -> new InvestigationToolItem(Mode.CAMERA));
    public static final RegistryObject<Item> AUDIO_RECORDER = ITEMS.register("audio_recorder", () -> new InvestigationToolItem(Mode.RECORDER));
    public static final RegistryObject<Item> FIELD_NOTEBOOK = ITEMS.register("field_notebook", () -> new InvestigationToolItem(Mode.NOTEBOOK));
    public static final RegistryObject<Item> FLASHLIGHT = ITEMS.register("flashlight", () -> new InvestigationToolItem(Mode.FLASHLIGHT));
    public static final RegistryObject<Item> EMF_DETECTOR = ITEMS.register("emf_detector", () -> new InvestigationToolItem(Mode.EMF));

    public static void register(IEventBus eventBus) { ITEMS.register(eventBus); }
}
