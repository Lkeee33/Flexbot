package com.bugsnag.android.performance.internal.plugins;

import androidx.annotation.RestrictTo;
import com.bugsnag.android.performance.OnSpanEndCallback;
import com.bugsnag.android.performance.OnSpanStartCallback;
import com.bugsnag.android.performance.PerformanceConfiguration;
import com.bugsnag.android.performance.PluginContext;
import com.bugsnag.android.performance.controls.SpanControlProvider;
import com.bugsnag.android.performance.internal.processing.TimeoutExecutor;
import com.bugsnag.android.performance.internal.util.Prioritized;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginContextImpl.kt */
/* JADX INFO: loaded from: classes27.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class PluginContextImpl implements PluginContext {
    public final ArrayList spanControlProviders;
    public final ArrayList spanEndCallbacks;
    public final ArrayList spanStartCallbacks;
    public final TimeoutExecutor timeoutExecutor;

    public PluginContextImpl(PerformanceConfiguration configuration, TimeoutExecutor timeoutExecutor) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(timeoutExecutor, "timeoutExecutor");
        this.timeoutExecutor = timeoutExecutor;
        this.spanStartCallbacks = new ArrayList();
        this.spanEndCallbacks = new ArrayList();
        this.spanControlProviders = new ArrayList();
    }

    @Override // com.bugsnag.android.performance.PluginContext
    public final void addOnSpanEndCallback(int i2, OnSpanEndCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.spanEndCallbacks.add(new Prioritized(i2, callback));
    }

    @Override // com.bugsnag.android.performance.PluginContext
    public final void addOnSpanStartCallback(int i2, OnSpanStartCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.spanStartCallbacks.add(new Prioritized(i2, callback));
    }

    @Override // com.bugsnag.android.performance.PluginContext
    public final void addSpanControlProvider(int i2, SpanControlProvider<?> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.spanControlProviders.add(new Prioritized(i2, provider));
    }
}
