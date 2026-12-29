package net.acoyt.acornlib.impl.index.client;

//? if > 26.3 {
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.variant.ParticleRenderPipelineVariant;
//? }

//? if > 26.1.2 && <= 26.3 {
/*import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.renderer.RenderPipelines;
*///? }

//? if > 1.21.4 && <= 26.1.2 {
/*import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.renderer.RenderPipelines;
*///? }

//? if > 1.21.11 && <= 26.1.2 {
/*import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.DepthStencilState;
import com.mojang.blaze3d.platform.CompareOp;
*///? }

/**
 * @author AcoYT
 */
public interface AcornRenderPipelines {
    //? if > 26.3 {
    // TODO(ender) This a "working" replacement for the previes code but you should not do this.
    //  The pipelines should be constrcutred in a RenderType or SingleQuadParticle.Layer, so you can pass the oit stage to it
    ParticleRenderPipelineVariant ADDITIVE_PARTICLE_VARIANT = new ParticleRenderPipelineVariant(
            "additive_particle", new ColorTargetState(BlendFunction.TRANSLUCENT), new DepthStencilState(CompareOp.LESS_THAN_OR_EQUAL, false), false, false
    );
    RenderPipeline ADDITIVE_PARTICLE = RenderPipelines.particle(new RenderPipelines.ParticleParameters(ADDITIVE_PARTICLE_VARIANT, null));
    //? } else if > 26.1.2 {
    /*RenderPipeline ADDITIVE_PARTICLE = RenderPipeline.builder(RenderPipelines.PARTICLE_SNIPPET)
            .withLocation("pipeline/eyes")
            .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
            .build();
    *///? } else if > 1.21.11 {
    /*RenderPipeline ADDITIVE_PARTICLE = RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET)
            .withLocation("pipeline/eyes")
            .withVertexShader("core/entity")
            .withFragmentShader("core/entity")
            .withShaderDefine("EMISSIVE")
            .withShaderDefine("NO_OVERLAY")
            .withShaderDefine("NO_CARDINAL_LIGHTING")
            .withSampler("Sampler0")
            .withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE))
            .withVertexFormat(DefaultVertexFormat.PARTICLE, VertexFormat.Mode.QUADS)
            .withDepthStencilState(new DepthStencilState(CompareOp.LESS_THAN_OR_EQUAL, false))
            .build();
    *///? } else if > 1.21.4 {
    /*RenderPipeline ADDITIVE_PARTICLE = RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET)
            .withLocation("pipeline/eyes")
            .withVertexShader("core/entity")
            .withFragmentShader("core/entity")
            .withShaderDefine("EMISSIVE")
            .withShaderDefine("NO_OVERLAY")
            .withShaderDefine("NO_CARDINAL_LIGHTING")
            .withSampler("Sampler0")
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthWrite(false)
            .withVertexFormat(DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS)
            .build();
    *///? }
}
