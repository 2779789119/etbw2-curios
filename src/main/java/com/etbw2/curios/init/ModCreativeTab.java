package com.etbw2.curios.init;

import com.etbw2.curios.Etbw2Curios;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTab {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Etbw2Curios.MOD_ID);

    public static final RegistryObject<CreativeModeTab> ETBW2_CURIOS = TABS.register("etbw2_curios",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.etbw2_curios"))
                    .icon(() -> new ItemStack(ModItems.SHADOW_AMULET.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.SHADOW_AMULET.get());
                        if (ModItems.NIGHTMARE_AMULET != null) {
                            output.accept(ModItems.NIGHTMARE_AMULET.get());
                        }
                    })
                    .build());
}
