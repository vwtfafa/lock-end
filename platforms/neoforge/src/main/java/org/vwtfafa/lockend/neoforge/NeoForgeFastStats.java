package org.vwtfafa.lockend.neoforge;

import dev.faststats.ErrorTracker;
import dev.faststats.FastStatsContext;
import dev.faststats.Metrics;
import dev.faststats.neoforge.FastStatsNeoForge;
import org.vwtfafa.lockend.core.ErrorProvenance;

/**
 * FastStats startup for the NeoForge adapter. Kept out of
 * {@link LockEndNeoForgeMod} so the mod class never links against the optional
 * SDK: it is compileOnly on NeoForge because FastStats publishes no 26.4
 * artifact yet, and the 26.3 artifact rejects Minecraft 26.4 at load time.
 */
final class NeoForgeFastStats {

    private NeoForgeFastStats() {
    }

    /**
     * @param token the FastStats project token
     * @return the live context, held by the caller so it stays referenced
     */
    static FastStatsContext start(String token) {
        ErrorTracker errorTracker = ErrorTracker.contextAware()
                // NeoForge loads every mod through one shared class loader, so
                // the loader-based context filter would also report errors
                // thrown by other mods. Only keep failures with one of our
                // frames in the stack trace.
                .addExclusionRule((thread, error) -> !ErrorProvenance.hasLockEndFrame(error));
        return FastStatsNeoForge.builder("lockend")
                .token(token)
                .errorTrackerService(errorTracker)
                .metrics(Metrics.Factory::create)
                .build();
    }
}
