package com.amazon.lastmile.mobile.telemetry;

import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.bugsnag.android.BreadcrumbType;
import com.bugsnag.android.OnErrorCallback;
import com.bugsnag.android.performance.SpanOptions;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: BugsnagDelegate.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J,\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH&J\u0018\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/telemetry/BugsnagDelegate;", "", "startSpan", "Lcom/bugsnag/android/performance/Span;", "name", "", "options", "Lcom/bugsnag/android/performance/SpanOptions;", "leaveBreadcrumb", "", "message", "metadata", "", "type", "Lcom/bugsnag/android/BreadcrumbType;", "notify", "throwable", "", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/bugsnag/android/OnErrorCallback;", "impl-bugsnag_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BugsnagDelegate {
    void leaveBreadcrumb(String message, Map<String, ? extends Object> metadata, BreadcrumbType type);

    void notify(Throwable throwable, OnErrorCallback callback);

    com.bugsnag.android.performance.Span startSpan(String name, SpanOptions options);
}
