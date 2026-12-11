package org.vwtfafa.lockend.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests the provenance rule that keeps the mod error trackers scoped to
 * Lock-End's own failures under a shared class loader.
 */
class ErrorProvenanceTest {

    @Test
    void anErrorThrownByThisModIsRecognised() {
        Throwable error = new IllegalStateException("boom");

        assertTrue(ErrorProvenance.hasLockEndFrame(error));
    }

    @Test
    void anErrorWhoseStackTraceOnlyHasForeignFramesIsIgnored() {
        Throwable error = new RuntimeException("from another mod");
        error.setStackTrace(new StackTraceElement[] {
                new StackTraceElement("com.example.other.Plugin", "run", "Plugin.java", 42)
        });

        assertFalse(ErrorProvenance.hasLockEndFrame(error));
    }

    @Test
    void anErrorWithoutAStackTraceIsIgnored() {
        Throwable error = new RuntimeException("no trace");
        error.setStackTrace(new StackTraceElement[0]);

        assertFalse(ErrorProvenance.hasLockEndFrame(error));
    }
}
