package network.vonix.deepspacesunfix;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;

/**
 * Client-only companion for the Deep Space surface-sun depth-test fix.
 *
 * <p>The behavior is entirely in {@code SurfaceSunDepthTestMixin}; this entrypoint exists only to
 * make the physical-side boundary explicit in NeoForge metadata and class loading.
 */
@Mod(value = "deepspacesunfix", dist = Dist.CLIENT)
public final class DeepSpaceSunFix {
    public DeepSpaceSunFix() {
        // The mixin is loaded from the client-only configuration declared in metadata.
    }
}
