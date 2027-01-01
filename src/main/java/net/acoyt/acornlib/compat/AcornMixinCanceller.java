package net.acoyt.acornlib.compat;

import com.bawnorton.mixinsquared.api.MixinCanceller;

import java.util.List;

/**
 * @author AcoYT
 */
public final class AcornMixinCanceller implements MixinCanceller {
    private static final List<String> PROTECTED = List.of(
            "net.acoyt.acornlib.impl.AcornLib", "net.acoyt.acornlib.impl.util.supporter.SupporterUtils"
    );

    @Override
    public boolean shouldCancel(List<String> targetClassNames, String mixinClassName) {
        if (mixinClassName.startsWith("net.acoyt.acornlib.")) {
            return false;
        }

        return targetClassNames.stream().anyMatch(target -> PROTECTED.contains(target.replace('/', '.')));
    }
}
