package com.primordial.nomendubium.batch;

import com.primordial.nomendubium.NomenDubiumPrimordial;
import java.lang.reflect.Method;

public final class BatchLoader {

    private static final String[] BATCH_CLASSES = {
        "com.primordial.nomendubium.batch.Batch1Content",
        "com.primordial.nomendubium.batch.Batch2Content",
        "com.primordial.nomendubium.batch.Batch3Content",
        "com.primordial.nomendubium.batch.Batch4Content",
        "com.primordial.nomendubium.batch.Batch5Content",
        "com.primordial.nomendubium.batch.Batch6Content"
    };

    private static boolean commonLoaded = false;
    private static boolean clientLoaded = false;

    private BatchLoader() {}

    public static synchronized void initCommon() {
        if (commonLoaded) return;
        commonLoaded = true;
        invokeOnAvailableBatches("registerCommon");
    }

    public static synchronized void initClient() {
        if (clientLoaded) return;
        clientLoaded = true;
        invokeOnAvailableBatches("registerClient");
    }

    private static void invokeOnAvailableBatches(String methodName) {
        for (String className : BATCH_CLASSES) {
            try {
                final Class<?> clazz = Class.forName(className);
                final Method m = clazz.getDeclaredMethod(methodName);
                m.invoke(null);
            } catch (ClassNotFoundException ignored) {
                // Batch not installed yet — cleanly skipped
            } catch (Exception e) {
                NomenDubiumPrimordial.LOGGER.error("Failed to invoke {} on {}", methodName, className, e);
            }
        }
    }
}
