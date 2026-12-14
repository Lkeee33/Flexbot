package com.amazon.rabbit.android.presentation.reactnative.perf;

import com.facebook.react.ReactHost;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReactNativeHostTracer.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u001e\u0010\n\u001a\u00060\u000bR\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\u001e\u0010\n\u001a\u00060\u000bR\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\bH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\u0003H&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/perf/ReactNativeHostTracerApi;", "", "install", "", "registerHost", "reactHost", "Lcom/facebook/react/ReactHost;", "info", "Lcom/amazon/rabbit/android/presentation/reactnative/perf/ReactRuntimeInfo;", "unregisterHost", "startHostSpan", "Lcom/amazon/rabbit/android/presentation/reactnative/perf/ReactNativeHostTracer$HostSpanHandle;", "Lcom/amazon/rabbit/android/presentation/reactnative/perf/ReactNativeHostTracer;", "hostClass", "", "runtimeInfo", "stampNavIntent", "uptimeMillis", "", "onPerceivedRenderContentAppeared", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ReactNativeHostTracerApi {
    void install();

    void onPerceivedRenderContentAppeared();

    void registerHost(ReactHost reactHost, ReactRuntimeInfo info);

    void stampNavIntent(long uptimeMillis);

    ReactNativeHostTracer.HostSpanHandle startHostSpan(String hostClass, ReactRuntimeInfo runtimeInfo);

    ReactNativeHostTracer.HostSpanHandle startHostSpan(String hostClass, ReactHost reactHost);

    void unregisterHost(ReactHost reactHost);
}
