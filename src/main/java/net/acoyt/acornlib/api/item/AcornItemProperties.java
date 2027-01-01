package net.acoyt.acornlib.api.item;

//~ if > 1.21.1 'getLocation()' -> 'location()' {
import net.acoyt.acornlib.impl.component.HitParticleComponent;
import net.acoyt.acornlib.impl.component.HitSoundComponent;
import net.acoyt.acornlib.impl.component.SweepParticleComponent;
import net.acoyt.acornlib.impl.index.AcornDataComponents;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Unit;
import net.minecraft.world.item.Item;

/**
 * @author AcoYT
 */
@SuppressWarnings("unused")
public class AcornItemProperties extends Item.Properties {
    public AcornItemProperties twoHanded() {
        this.component(AcornDataComponents.TWO_HANDED, Unit.INSTANCE);
        return this;
    }

    public AcornItemProperties followsCam() {
        this.component(AcornDataComponents.FOLLOWS_CAM, Unit.INSTANCE);
        return this;
    }

    public AcornItemProperties showHand() {
        this.component(AcornDataComponents.SHOW_HAND, Unit.INSTANCE);
        return this;
    }

    public AcornItemProperties undroppable() {
        this.component(AcornDataComponents.UNDROPPABLE, Unit.INSTANCE);
        return this;
    }

    public AcornItemProperties skin(String skin) {
        this.component(AcornDataComponents.SKIN, skin);
        return this;
    }

    public AcornItemProperties secondaryModel(Identifier modelId) {
        this.component(AcornDataComponents.SECONDARY_MODEL, modelId);
        return this;
    }

    public AcornItemProperties tertiaryModel(Identifier modelId) {
        this.component(AcornDataComponents.TERTIARY_MODEL, modelId);
        return this;
    }

    public AcornItemProperties hitParticle(ParticleOptions particle) {
        this.component(AcornDataComponents.HIT_PARTICLE, new HitParticleComponent(particle, 0));
        return this;
    }

    public AcornItemProperties hitParticle(ParticleOptions particle, int count) {
        this.component(AcornDataComponents.HIT_PARTICLE, new HitParticleComponent(particle, count));
        return this;
    }

    public AcornItemProperties hitSound(SoundEvent soundEvent) {
        this.component(AcornDataComponents.HIT_SOUND, new HitSoundComponent(soundEvent.location(), false));
        return this;
    }

    public AcornItemProperties hitSound(SoundEvent soundEvent, boolean randomPitch) {
        this.component(AcornDataComponents.HIT_SOUND, new HitSoundComponent(soundEvent.location(), randomPitch));
        return this;
    }

    public AcornItemProperties sweepParticle(int base, int shadow) {
        this.component(AcornDataComponents.SWEEP_PARTICLE, new SweepParticleComponent(base, shadow));
        return this;
    }
}
//~ }