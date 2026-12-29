package net.acoyt.acornlib.mixin;

import net.acoyt.acornlib.api.effect.UnclearableEffect;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.commands.EffectCommands;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Collection;

import net.minecraft.core.Holder;

//? if >26.3
import net.minecraft.commands.arguments.ResourceOrTagArgument;

/**
 * @author AcoYT
 */
@Mixin(EffectCommands.class)
public abstract class EffectCommandsMixin {
    @Inject(method = "clearEffects", at = @At("TAIL"))
    private static void acornlib$clearWithCommands(CommandSourceStack source, Collection<? extends Entity> entities, CallbackInfoReturnable<Integer> cir) {
        for (Entity entity : entities) {
            if (entity instanceof LivingEntity living) {
                for (MobEffectInstance instance : living.getActiveEffects()) {
                    if (instance.getEffect().value() instanceof UnclearableEffect) {
                        living.removeEffect(instance.getEffect());
                    }
                }
            }
        }
    }

    @Inject(method = "clearEffect", at = @At("TAIL"))
    //? if >26.3 {
    private static void acornlib$clearWithCommands(CommandSourceStack source, Collection<? extends Entity> entities, ResourceOrTagArgument.Result<MobEffect> elementOrTag, CallbackInfoReturnable<Integer> cir) {
        elementOrTag.unwrap()
                .ifLeft((effectHolder) -> {
                    for (Entity entity : entities) {
                        if (entity instanceof LivingEntity living) {
                            if (effectHolder.value() instanceof UnclearableEffect) {
                                living.removeEffect(effectHolder);
                            }
                        }
                    }
                })
                .ifRight(holders -> {
                    var effects = holders.stream().filter(holder -> holder.value() instanceof UnclearableEffect).toList();
                    if (!effects.isEmpty()) {
                        for (Entity entity : entities) {
                            if (entity instanceof LivingEntity living) {
                                for (Holder<MobEffect> holder : effects) {
                                    living.removeEffect(holder);
                                }
                            }
                        }
                    }
                });
    }
    //?} else {
//    private static void acornlib$clearWithCommands(CommandSourceStack source, Collection<? extends Entity> entities, Holder<MobEffect> effectHolder, CallbackInfoReturnable<Integer> cir) {
//        for (Entity entity : entities) {
//            if (entity instanceof LivingEntity living) {
//                if (effectHolder.value() instanceof UnclearableEffect) {
//                    living.removeEffect(effectHolder);
//                }
//            }
//        }
//    }
    //?}
}
