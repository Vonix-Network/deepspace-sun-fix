package network.vonix.deepspacesunfix.mixin;

import world.landfall.deepspace.render.SunRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * Changes only Deep Space's surface-sun depth-test enum value.
 *
 * <p>Deep Space 1.0.1 creates {@code SURFACE_SUN_DEPTH_TEST} in {@code SunRenderer.<clinit>} with
 * the Veil shard name {@code deepspace_surface_sun_always} and OpenGL constant 519
 * ({@code GL_ALWAYS}). Replacing that constructor argument with 515 ({@code GL_LEQUAL}) keeps
 * every other render-state choice and every galaxy-sun path untouched.
 */
@Mixin(value = SunRenderer.class, remap = false)
public abstract class SurfaceSunDepthTestMixin {
    @ModifyArg(
            method = "<clinit>",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/RenderStateShard$DepthTestStateShard;<init>(Ljava/lang/String;I)V"
            ),
            index = 1,
            expect = 1,
            remap = false
    )
    private static int deepspacesunfix$surfaceDepthTest(int original) {
        return 515;
    }
}
