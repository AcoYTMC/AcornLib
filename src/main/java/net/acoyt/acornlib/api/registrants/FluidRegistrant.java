package net.acoyt.acornlib.api.registrants;

import net.acoyt.acornlib.api.template.RegistrantBase;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.Fluid;

/**
 * @author AcoYT
 */
public class FluidRegistrant extends RegistrantBase<Fluid> {
    public FluidRegistrant(String modId) {
        super(modId, BuiltInRegistries.FLUID);
    }

    @Deprecated
    @Override
    public void registerLang(HolderLookup.Provider provider, FabricLanguageProvider.TranslationBuilder builder) {
        // Fluids don't have lang
    }
}
