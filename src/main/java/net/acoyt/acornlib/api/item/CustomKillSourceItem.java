package net.acoyt.acornlib.api.item;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;

/**
 * @author AcoYT
 */
public interface CustomKillSourceItem {
    DamageSource getKillSource(@Nullable LivingEntity living);
}
