package dev.cinematicbackpackcompat.mixin;

import dev.dyslexic.cinematic.client.BackpackGuideEntries;
import java.util.List;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Adds backpack recipes to the cinematic recipe guide after its normal update. */
@Mixin(targets = "dev.dyslexic.cinematic.client.TableRecipeGuide", remap = false)
public abstract class TableRecipeGuideMixin {
    @Shadow @Final private List<?> entries;
    @Shadow private int indexed;
    @Shadow private int revision;
    @Shadow private List<?> snapshot;

    private int cinematicBackpackCompat$lastIndexed = Integer.MIN_VALUE;
    private int cinematicBackpackCompat$lastSize = -1;

    @Inject(method = "tick()V", at = @At("RETURN"), remap = false)
    private void cinematicBackpackCompat$appendRecipeEntries(CallbackInfo ci) {
        if (indexed == cinematicBackpackCompat$lastIndexed
                && entries.size() == cinematicBackpackCompat$lastSize) {
            return;
        }

        int before = entries.size();
        BackpackGuideEntries.append(entries);
        int after = entries.size();
        cinematicBackpackCompat$lastIndexed = indexed;
        cinematicBackpackCompat$lastSize = after;

        if (after != before) {
            // Refresh availability and search after adding entries.
            snapshot = List.of();
            revision++;
        }
    }
}
