package net.acoyt.acornlib.impl.util;

import net.acoyt.acornlib.api.template.CompatMixinPlugin;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;

import java.util.ArrayList;
import java.util.List;

//? if > 1.21.1
import java.util.Arrays;

/**
 * @author AcoYT
 */
@SuppressWarnings("ALL")
public class AcornMixinPlugin extends CompatMixinPlugin {
    public AcornMixinPlugin() {
        super("net.acoyt.acornlib.mixin.");
    }

    @Override
    public List<String> getMixins() {
        EnvType environment = FabricLoader.getInstance().getEnvironmentType();
        List<String> mixins = new ArrayList<>(super.getMixins());
        //? if > 1.21.1 {
        mixins.add("HappyGhastMixin");
        mixins.add("helper.PropertiesMixin");

        if (environment == EnvType.CLIENT) {
            mixins.addAll(Arrays.asList(
                    "access.HappyGhastRendererMixin", "access.HappyGhastRenderStateMixin",
                    "access.AvatarRendererMixin", "access.AvatarRenderStateMixin",
                    "access.HumanoidMobRendererMixin", "access.HumanoidRenderStateMixin"
            ));
        }
        //? } else {
        /*if (environment == EnvType.CLIENT) {
            mixins.add("client.ItemEntityRendererMixin");
            mixins.add("client.ItemRendererMixin");
            mixins.add("client.ModelBakeryMixin");
            mixins.add("client.GuiGraphicsExtractorMixin");
        }
        *///? }

        return mixins;
    }
}
