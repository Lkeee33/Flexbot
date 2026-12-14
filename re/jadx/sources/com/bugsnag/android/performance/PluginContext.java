package com.bugsnag.android.performance;

import com.bugsnag.android.performance.controls.SpanControlProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Plugin.kt */
/* JADX INFO: loaded from: classes27.dex */
public interface PluginContext {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int HIGH_PRIORITY = 0;
    public static final int LOW_PRIORITY = 100000;
    public static final int NORM_PRIORITY = 50000;

    /* JADX INFO: compiled from: Plugin.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bugsnag/android/performance/PluginContext$Companion;", "", "()V", "HIGH_PRIORITY", "", "LOW_PRIORITY", "NORM_PRIORITY", "bugsnag-android-performance-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int HIGH_PRIORITY = 0;
        public static final int LOW_PRIORITY = 100000;
        public static final int NORM_PRIORITY = 50000;

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Plugin.kt */
    public static final class DefaultImpls {
        public static void addOnSpanEndCallback(PluginContext pluginContext, OnSpanEndCallback callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            pluginContext.addOnSpanEndCallback(50000, callback);
        }

        public static /* synthetic */ void addOnSpanEndCallback$default(PluginContext pluginContext, int i2, OnSpanEndCallback onSpanEndCallback, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addOnSpanEndCallback");
            }
            if ((i3 & 1) != 0) {
                i2 = 50000;
            }
            pluginContext.addOnSpanEndCallback(i2, onSpanEndCallback);
        }

        public static void addOnSpanStartCallback(PluginContext pluginContext, OnSpanStartCallback callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            pluginContext.addOnSpanStartCallback(50000, callback);
        }

        public static /* synthetic */ void addOnSpanStartCallback$default(PluginContext pluginContext, int i2, OnSpanStartCallback onSpanStartCallback, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addOnSpanStartCallback");
            }
            if ((i3 & 1) != 0) {
                i2 = 50000;
            }
            pluginContext.addOnSpanStartCallback(i2, onSpanStartCallback);
        }

        public static void addSpanControlProvider(PluginContext pluginContext, SpanControlProvider<?> provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            pluginContext.addSpanControlProvider(50000, provider);
        }

        public static /* synthetic */ void addSpanControlProvider$default(PluginContext pluginContext, int i2, SpanControlProvider spanControlProvider, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSpanControlProvider");
            }
            if ((i3 & 1) != 0) {
                i2 = 50000;
            }
            pluginContext.addSpanControlProvider(i2, spanControlProvider);
        }
    }

    void addOnSpanEndCallback(int i2, OnSpanEndCallback onSpanEndCallback);

    void addOnSpanStartCallback(int i2, OnSpanStartCallback onSpanStartCallback);

    void addSpanControlProvider(int i2, SpanControlProvider<?> spanControlProvider);
}
