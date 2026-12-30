package br.com.cacadoresdelendas.item;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Equipamento fictício usado no ciclo de investigação paranormal. */
public class InvestigationToolItem extends Item {
    public enum Mode { CAMERA, RECORDER, EMF, NOTEBOOK, FLASHLIGHT }
    private final Mode mode;

    public InvestigationToolItem(Mode mode) {
        super(new Item.Properties().stacksTo(1));
        this.mode = mode;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
            switch (mode) {
                case CAMERA -> {
                    boolean found = level.random.nextInt(4) == 0;
                    serverPlayer.sendSystemMessage(Component.literal(found
                        ? "§b[CÂMERA] Uma silhueta apareceu por um instante na lente. Evidência registrada!"
                        : "§7[CÂMERA] Nenhuma anomalia visível. Continue procurando."));
                    if (found) addEvidence(serverPlayer);
                }
                case RECORDER -> {
                    boolean found = level.random.nextInt(3) == 0;
                    serverPlayer.sendSystemMessage(Component.literal(found
                        ? "§d[ÁUDIO] O gravador captou uma voz distante. Evidência registrada!"
                        : "§7[ÁUDIO] Apenas ruído ambiente nesta gravação."));
                    if (found) addEvidence(serverPlayer);
                }
                case EMF -> {
                    int levelReading = level.random.nextInt(5) + 1;
                    serverPlayer.sendSystemMessage(Component.literal("§e[EMF] Leitura: " + levelReading + "/5"
                        + (levelReading >= 4 ? " — atividade incomum detectada!" : " — sinal baixo.")));
                    if (levelReading >= 4) addEvidence(serverPlayer);
                }
                case NOTEBOOK -> {
                    int evidence = serverPlayer.getPersistentData().getInt("cld_evidence");
                    serverPlayer.sendSystemMessage(Component.literal("§6[DIÁRIO] Evidências coletadas: " + evidence
                        + ". Registre locais, horários e acontecimentos."));
                }
                case FLASHLIGHT -> serverPlayer.sendSystemMessage(Component.literal(
                    "§e[ LANTERNA ] Você verifica o ambiente ao redor. Fique atento aos sons."));
            }
            player.getCooldowns().addCooldown(this, 30);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    private static void addEvidence(ServerPlayer player) {
        int count = player.getPersistentData().getInt("cld_evidence") + 1;
        player.getPersistentData().putInt("cld_evidence", count);
        player.sendSystemMessage(Component.literal("§a[INVESTIGAÇÃO] Total de evidências: " + count));
    }
}
