package net.acoyt.acornlib.api.template;

import com.mojang.logging.LogUtils;
import net.acoyt.acornlib.api.annotation.DevelopmentOnly;
import net.acoyt.acornlib.api.annotation.RequiresMod;
import net.acoyt.acornlib.impl.AcornLib;
import net.fabricmc.loader.api.FabricLoader;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.service.MixinService;

import java.io.IOException;
import java.util.*;

import static net.acoyt.acornlib.api.util.MiscUtils.ifDev;

/**
 * @author AcoYT
 */
@SuppressWarnings("ALL")
public abstract class CompatMixinPlugin implements IMixinConfigPlugin {
    public final String packageRoot;
    public final Logger logger;
    public final Map<String, String> overrides = new HashMap<>();

    private List<String> loadedMods = new ArrayList<>();
    public int index = 0;

    public CompatMixinPlugin(String packageRoot, Logger logger) {
        if (packageRoot.startsWith(".")) packageRoot.replaceFirst(".", "");
        this.packageRoot = packageRoot;
        this.logger = logger;
    }

    public CompatMixinPlugin(String packageRoot, String id) {
        this(packageRoot, LoggerFactory.getLogger(id));
    }

    public CompatMixinPlugin(String packageRoot) {
        this(packageRoot, LogUtils.getLogger());
    }

    @Override
    public void onLoad(String mixinPackage) {
        this.loadedMods = FabricLoader.getInstance().getAllMods().stream()
                .map(container -> container.getMetadata().getId())
                .toList();
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        boolean value = false;

        if (AcornLib.isDev() && index == 0) {
            logger.info(packageRoot + " Mixins:");
        }

        if (mixinClassName.startsWith(packageRoot)) {
            if (AcornLib.isDev()) {
                logger.info(index + ") " + mixinClassName + ": " + targetClassName);
                index++;
            }

            String pathName = mixinClassName.replace(packageRoot, "");
            if (pathName.startsWith("compat.")) {
                String formattedId = formatCompat(pathName);
                value = FabricLoader.getInstance().isModLoaded(overrides.getOrDefault(formattedId, formattedId));
            }
        }

        try {
            ClassNode clazz = MixinService.getService().getBytecodeProvider().getClassNode(mixinClassName);
            return value && testForAnnotations(clazz, mixinClassName);
        } catch (ClassNotFoundException | IOException e) {
            return value;
        }
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}

    @Override
    public List<String> getMixins() {
        return List.of();
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}

    public static String formatCompat(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }

        text = text.replace("compat.", "");

        StringBuilder builder = new StringBuilder();

        boolean ignoreRest = false;
        for (char ch : text.toCharArray()) {
            if (ch == '.') {
                ignoreRest = true;
            } else if (!ignoreRest) {
                builder.append(ch);
            }
        }

        return builder.toString();
    }

    private boolean testForAnnotations(ClassNode mixinClass, String mixinClassName) {
        boolean annotatedDev = false;
        if (mixinClass.visibleAnnotations != null) {
            for (AnnotationNode node : mixinClass.visibleAnnotations) {
                if (node.desc.equals(Type.getDescriptor(DevelopmentOnly.class))) {
                    annotatedDev = true;
                    continue;
                }

                if (node.desc.equals(Type.getDescriptor(RequiresMod.class))) {
                    if (!isModPresent(node, mixinClassName)) return false;
                }
            }
        }

        return !annotatedDev || FabricLoader.getInstance().isDevelopmentEnvironment();
    }

    private boolean isModPresent(AnnotationNode node, String mixinClassName) {
        String value = getNodeValue(node, "value", "");
        if (value.isEmpty()) throw new IllegalArgumentException("Checked modId must not be blank");
        if (!loadedMods.contains(value)) {
            ifDev(() -> logger.debug("Skipping mixin {}. Mod {} is not loaded", mixinClassName, value));
            return false;
        }

        return true;
    }

    @SuppressWarnings("unchecked")
    private static <T> T getNodeValue(AnnotationNode node, String key, T fallback) {
        if (node.values == null) return fallback;

        for (int i = 0; i < node.values.size(); i++) {
            if (key.equals(node.values.get(i))) {
                return (T) node.values.get(i + 1);
            }
        }

        return fallback;
    }
}
