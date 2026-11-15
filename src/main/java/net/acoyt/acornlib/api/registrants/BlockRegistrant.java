package net.acoyt.acornlib.api.registrants;

//~ if > 1.21.11 'itemgroup.v1.ItemGroupEvents' -> 'creativetab.v1.CreativeModeTabEvents' {
//~ if > 1.21.11 'ItemGroupEvents' -> 'CreativeModeTabEvents' {
//~ if > 1.21.11 'ModifyEntries' -> 'ModifyOutput' {
//~ if > 1.21.11 'modifyEntriesEvent' -> 'modifyOutputEvent' {

//? if > 26.1.2
import net.acoyt.acornlib.api.block.WrappedBlock;
import net.acoyt.acornlib.api.template.RegistrantBase;
import net.acoyt.acornlib.impl.util.interfaces.LangDiffering;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.locale.Language;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;

import static net.acoyt.acornlib.api.util.MiscUtils.formatString;

//? if > 1.21.3 {
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

//? } else {
//? }

/**
 * @author AcoYT
 */
public class BlockRegistrant extends RegistrantBase<Block> {
    public final Map<ItemLike, List<ResourceKey<CreativeModeTab>>> toGroup = new HashMap<>();

    public BlockRegistrant(String modId) {
        super(modId, BuiltInRegistries.BLOCK);
    }

    //? if > 1.21.3 {
    public Block register(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties) {
        Block block = Blocks.register(ResourceKey.create(Registries.BLOCK, this.id(name)), factory, properties);
        this.toRegister.add(block);
        return block;
    }

    //~ if > 26.1.2 ' Block ' -> ' WrappedBlock<Block> '
    public WrappedBlock<Block> registerWithItem(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties) {
        Block block = this.register(name, factory, properties);
        Items.registerItem(ResourceKey.create(Registries.ITEM, this.id(name)), itemSettings -> new BlockItem(block, itemSettings), new Item.Properties().useBlockDescriptionPrefix());
        //~ if > 26.1.2 'block' -> 'new WrappedBlock<>(block)'
        return new WrappedBlock<>(block);
    }

    //~ if > 26.1.2 ' Block ' -> ' WrappedBlock<Block> '
    public WrappedBlock<Block> registerWithItem(String name, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties, BiFunction<Block, Item.Properties, Item> itemFactory) {
        Block block = this.register(name, blockFactory, properties);
        Items.registerItem(ResourceKey.create(Registries.ITEM, this.id(name)), itemSettings -> itemFactory.apply(block, itemSettings), new Item.Properties());
        //~ if > 26.1.2 'block' -> 'new WrappedBlock<>(block)'
        return new WrappedBlock<>(block);
    }

    public Block registerWithItem(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties, ResourceKey<CreativeModeTab>[] groups) {
        Block block = this.register(name, factory, properties);
        Item item = Items.registerItem(ResourceKey.create(Registries.ITEM, this.id(name)), itemSettings -> new BlockItem(block, itemSettings), new Item.Properties().useBlockDescriptionPrefix());
        this.toGroup.put(item, Arrays.asList(groups));
        return block;
    }
    //? } else {
    /*public Block register(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties) {
        Block block = Registry.register(BuiltInRegistries.BLOCK, this.id(name), factory.apply(properties));
        this.toRegister.add(block);
        return block;
    }

    public Block registerWithItem(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties) {
        Block block = this.register(name, factory, properties);
        Registry.register(BuiltInRegistries.ITEM, this.id(name), new BlockItem(block, new Item.Properties()));
        return block;
    }

    public Block registerWithItem(String name, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties, BiFunction<Block, Item.Properties, Item> itemFactory) {
        Block block = this.register(name, blockFactory, properties);
        Registry.register(BuiltInRegistries.ITEM, this.id(name), itemFactory.apply(block, new Item.Properties()));
        return block;
    }

    public Block registerWithItem(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties, ResourceKey<CreativeModeTab>[] groups) {
        Block block = this.registerWithItem(name, factory, properties);
        this.toGroup.put(block, Arrays.asList(groups));
        return block;
    }
    *///? }

    public void registerToGroups() {
        this.toGroup.forEach((item, keys) -> {
            for (ResourceKey<CreativeModeTab> itemGroup : keys) {
                CreativeModeTabEvents.modifyOutputEvent(itemGroup).register(entries -> entries.accept(item));
            }
        });
    }

    public void registerLang(HolderLookup.Provider provider, FabricLanguageProvider.TranslationBuilder builder) {
        this.toRegister.forEach(block -> {
            if (block instanceof LangDiffering differing) {
                Optional<String> key = differing.getDifferedKey(block);
                String translationKey = key.orElse(block.getDescriptionId());
                Identifier id = getId(block);
                if (!Language.getInstance().has(translationKey)) {
                    builder.add(key.orElse(block.getDescriptionId()), formatString(id.getPath()));
                }
            } else {
                Identifier id = getId(block);
                builder.add(block, formatString(id.getPath()));
            }
        });
    }
}
//~}
//~}
//~}
//~}