package net.acoyt.acornlib.impl.block;

import net.acoyt.acornlib.impl.index.AcornBlocks;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

/**
 * @author AcoYT
 */
public class PlushBlockItem extends BlockItem {
    public final int descColor;

    public PlushBlockItem(Block block, Properties properties, int descColor) {
        //? if > 1.21.1 {
        super(block, properties.overrideDescription(block.getDescriptionId()));
        //? } else {
        /*super(block, properties);
        *///? }
        this.descColor = descColor;
    }

    public PlushBlockItem(Block block, Properties properties) {
        this(block, properties, -1);
    }

    @Override
    public Component getName(ItemStack stack) {
        //~ if > 26.1.2 'PLUSH' -> 'PLUSH.get()'
        if (this.getBlock() == AcornBlocks.CLOWN_ACO_PLUSH.get() || this.getBlock() == AcornBlocks.FESTIVE_ACO_PLUSH.get()) {
            //~ if > 26.1.2 'PLUSH' -> 'PLUSH.get()'
            return AcornBlocks.ACO_PLUSH.get().getName();
        }

        return super.getName(stack);
    }
}
