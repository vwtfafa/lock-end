package org.vwtfafa.lockend.core;

/**
 * Classifies throwables by their origin. The Fabric and NeoForge adapters
 * share one class loader with every other installed mod, so the FastStats
 * error tracker needs an explicit provenance check instead of relying on the
 * class loader alone.
 *
 * <p>Plain Java only: this helper must stay free of platform and FastStats
 * dependencies so both adapters can reuse it.</p>
 */
public final class ErrorProvenance {

    /** Package prefix of every Lock-End class on every platform. */
    public static final String PACKAGE_PREFIX = "org.vwtfafa.lockend.";

    private ErrorProvenance() {
    }

    /**
     * @param error the throwable to inspect
     * @return whether the stack trace contains a frame from a Lock-End class
     */
    public static boolean hasLockEndFrame(Throwable error) {
        for (StackTraceElement element : error.getStackTrace()) {
            if (element.getClassName().startsWith(PACKAGE_PREFIX)) {
                return true;
            }
        }
        return false;
    }
}
