package net.atobaazul.sccombat.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.atobaazul.sccombat.SCCombat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import software.bernie.geckolib.cache.object.GeoBone;
import top.ribs.scguns.client.render.gun.animated.AnimatedGunRenderer;
import top.ribs.scguns.item.animated.AnimatedGunItem;

@Mixin(AnimatedGunRenderer.class)
public abstract class AnimatedGunRendererMixin {
    @Shadow protected abstract boolean shouldRenderArms();

    @WrapMethod(method = "renderPlayerArms", remap = false)
    private void sccombat$shouldRenderArms(Minecraft client, PoseStack poseStack, GeoBone bone, AnimatedGunItem animatable, int packedLight, int packedOverlay, Operation<Void> original) {
        original.call(client, poseStack, bone, animatable, packedLight, packedOverlay);

        if (client.player == null) return;

        PlayerRenderer playerEntityRenderer = (PlayerRenderer) client.getEntityRenderDispatcher().getRenderer(client.player);

        PlayerModel<AbstractClientPlayer> playerEntityModel = playerEntityRenderer.getModel();

        playerEntityModel.rightArm.visible = shouldRenderArms();
        playerEntityModel.leftArm.visible = shouldRenderArms();
    }
}
