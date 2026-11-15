package net.acoyt.acornlib.mixin.compat.trinkets;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.acoyt.acornlib.impl.index.tag.AcornItemTags;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Optional;

//? if > 1.21.11 {
import eu.pb4.trinkets.api.TrinketAttachment;
import eu.pb4.trinkets.api.TrinketSlotAccess;
import eu.pb4.trinkets.api.TrinketsApi;

//? } else {
/*import dev.emi.trinkets.api.SlotReference;
import dev.emi.trinkets.api.TrinketComponent;
import dev.emi.trinkets.api.TrinketsApi;
import net.minecraft.util.Tuple;
*///? }

//? if > 1.21.1 {
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
//? } else {
/*import net.minecraft.client.renderer.entity.layers.CustomHeadLayer;
*///? }

/**
 * @author AcoYT
 */
//~ if > 1.21.1 'CustomHeadLayer' -> 'LivingEntityRenderer'
@Mixin(LivingEntityRenderer.class)
public abstract class HatTrinketMixin {
    //? if > 1.21.1 {
    @WrapOperation(
            method = "extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;getItemBySlot(Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;"
            )
    )
    //? } else {
    /*@WrapOperation(
            method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;getItemBySlot(Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;"
            )
    )
    *///? }
    private ItemStack acornlib$changeHeadStack(LivingEntity instance, EquipmentSlot equipmentSlot, Operation<ItemStack> original) {
        return acornlib$getPlushTrinket(instance).orElse(original.call(instance, equipmentSlot));
    }

    @Unique
    private Optional<ItemStack> acornlib$getPlushTrinket(LivingEntity living) {
        if (!FabricLoader.getInstance().isModLoaded("trinkets") && !FabricLoader.getInstance().isModLoaded("trinkets_updated")) return Optional.empty();
        //? if > 1.21.11 {
        TrinketAttachment attachment = TrinketsApi.getAttachment(living);
        if (attachment == null) return Optional.empty();

        for (TrinketSlotAccess access : attachment.equipped(stack -> stack.is(AcornItemTags.PLUSHIES), true)) {
            if (access.slotType().getId().equals("head/hat") && access.get().is(AcornItemTags.PLUSHIES)) {
                return Optional.of(access.get());
            }
        }
        //? } else {
        /*Optional<TrinketComponent> attachment = TrinketsApi.getTrinketComponent(living);
        if (attachment.isEmpty()) return Optional.empty();

        TrinketComponent component = attachment.get();
        for (Tuple<SlotReference, ItemStack> tuple : component.getEquipped(stack -> stack.is(AcornItemTags.PLUSHIES))) {
            if (tuple.getA().inventory().getSlotType().getId().equals("head/hat") && tuple.getB().is(AcornItemTags.PLUSHIES)) {
                return Optional.of(tuple.getB());
            }
        }
        *///? }

        return Optional.empty();
    }
}
