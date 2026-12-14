package com.amazon.rabbit.android.pioneer.internal.telemetry;

import com.facebook.react.ReactHost;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReactHostTracer.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/pioneer/internal/telemetry/ReactHostTracer;", "", "registerHost", "", "reactHost", "Lcom/facebook/react/ReactHost;", "runtime", "", "bundleSource", "bundleVersion", "unregisterHost", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ReactHostTracer {
    void registerHost(ReactHost reactHost, String runtime, String bundleSource, String bundleVersion);

    void unregisterHost(ReactHost reactHost);
}
