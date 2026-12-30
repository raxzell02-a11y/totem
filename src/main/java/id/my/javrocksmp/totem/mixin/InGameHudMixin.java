package id.my.javrocksmp.totem.mixin;

import id.my.javrocksmp.totem.JavRockTotemClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class InGameHudMixin {
    @Inject(method = "tick()V", at = @At("HEAD"))
    private void javrock$tickOverlay(CallbackInfo ci) {
        JavRockTotemClient.tickReviveOverlay();
    }

    @Inject(method = "render", at = @At("TAIL"))
    private void javrock$renderTotemPhotoOverlay(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        float progress = JavRockTotemClient.getReviveProgress(tickCounter.getDynamicDeltaTicks());
        if (progress <= 0.0f) return;

        int width = context.getScaledWindowWidth();
        int height = context.getScaledWindowHeight();
        int size = Math.min(width, height) / 2;
        int x = (width - size) / 2;
        int y = (height - size) / 2 + (int) ((1.0f - progress) * 24.0f);

        context.drawTexture(
            RenderPipelines.GUI_TEXTURED,
            JavRockTotemClient.TOTEM_PHOTO_TEXTURE,
            x, y,
            0.0f, 0.0f,
            size, size,
            size, size
        );
    }
}
