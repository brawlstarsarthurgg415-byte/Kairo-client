package dev.kairo.mixin;

import dev.kairo.modules.PlayerHighlightModule;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * Destaque de jogadores: troca apenas a cor (ARGB) passada ao modelo que o jogo ja ia desenhar.
 * Duas variantes do alvo (a classe dona do metodo muda entre mapeamentos); com require = 0 o jogo
 * nunca falha ao iniciar: no pior caso o destaque simplesmente nao aparece.
 */
@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {
    private static final String RENDER = "render(Lnet/minecraft/entity/LivingEntity;FFLnet/minecraft/client/util/math/MatrixStack;"
        + "Lnet/minecraft/client/render/VertexConsumerProvider;I)V";

    @ModifyArg(method = RENDER, index = 4, require = 0,
        at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/render/entity/model/EntityModel;render(Lnet/minecraft/client/util/math/MatrixStack;"
                + "Lnet/minecraft/client/render/VertexConsumer;III)V"))
    private int kairo$tintA(int color, LivingEntity entity, float yaw, float tickDelta, MatrixStack matrices,
                            VertexConsumerProvider vertexConsumers, int light) {
        return PlayerHighlightModule.tint(entity, color);
    }

    @ModifyArg(method = RENDER, index = 4, require = 0,
        at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/model/Model;render(Lnet/minecraft/client/util/math/MatrixStack;"
                + "Lnet/minecraft/client/render/VertexConsumer;III)V"))
    private int kairo$tintB(int color, LivingEntity entity, float yaw, float tickDelta, MatrixStack matrices,
                            VertexConsumerProvider vertexConsumers, int light) {
        return PlayerHighlightModule.tint(entity, color);
    }
}
