package id.my.javrocksmp.totem;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.util.Identifier;

public class JavRockTotemClient implements ClientModInitializer {
    public static final String MOD_ID = "javrock_totem_overlay";
    public static final Identifier TOTEM_PHOTO_TEXTURE = Identifier.of("minecraft", "textures/item/totem_of_undying.png");

    private static int reviveTicks = 0;
    private static final int MAX_REVIVE_TICKS = 45;

    @Override
    public void onInitializeClient() {
        // Client-side totem photo overlay initialized
    }

    public static void triggerReviveOverlay() {
        reviveTicks = MAX_REVIVE_TICKS;
    }

    public static void tickReviveOverlay() {
        if (reviveTicks > 0) {
            reviveTicks--;
        }
    }

    public static float getReviveProgress(float tickDelta) {
        if (reviveTicks <= 0) return 0.0f;
        return Math.max(0.0f, Math.min(1.0f, (reviveTicks - tickDelta) / (float) MAX_REVIVE_TICKS));
    }
}
