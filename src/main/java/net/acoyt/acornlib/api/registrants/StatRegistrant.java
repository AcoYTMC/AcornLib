package net.acoyt.acornlib.api.registrants;

import net.acoyt.acornlib.api.template.RegistrantBase;
import net.acoyt.acornlib.api.util.MiscUtils;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.stats.StatFormatter;
import net.minecraft.stats.Stats;

/**
 * @author AcoYT
 */
public class StatRegistrant extends RegistrantBase<Identifier> {
    public StatRegistrant(String modId) {
        super(modId, BuiltInRegistries.CUSTOM_STAT);
    }

    public Identifier register(String id, StatFormatter formatter) {
        Identifier location = this.id(id);
        this.register(id, location);
        Stats.CUSTOM.get(location, formatter);
        return location;
    }

    @Override
    public void registerLang(HolderLookup.Provider provider, FabricLanguageProvider.TranslationBuilder builder) {
        this.toRegister.forEach(stat -> {
            builder.add(stat.toLanguageKey("stat"), MiscUtils.formatString(stat.getPath()));
        });
    }
}
