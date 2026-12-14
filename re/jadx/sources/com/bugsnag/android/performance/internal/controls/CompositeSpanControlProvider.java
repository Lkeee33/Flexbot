package com.bugsnag.android.performance.internal.controls;

import androidx.annotation.RestrictTo;
import com.bugsnag.android.performance.controls.SpanControlProvider;
import com.bugsnag.android.performance.controls.SpanQuery;
import com.bugsnag.android.performance.internal.util.Prioritized;
import com.bugsnag.android.performance.internal.util.PrioritizedSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompositeSpanControlProvider.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/bugsnag/android/performance/internal/controls/CompositeSpanControlProvider;", "Lcom/bugsnag/android/performance/controls/SpanControlProvider;", "", "<init>", "()V", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class CompositeSpanControlProvider implements SpanControlProvider<Object> {
    public final PrioritizedSet<SpanControlProvider<?>> providers = new PrioritizedSet<>();

    @Override // com.bugsnag.android.performance.controls.SpanControlProvider
    public final <Q extends SpanQuery<? extends Object>> Object get(Q query) {
        Intrinsics.checkNotNullParameter(query, "query");
        for (Prioritized<SpanControlProvider<?>> prioritized : this.providers.values) {
            SpanControlProvider<?> spanControlProvider = prioritized.value;
            Intrinsics.checkNotNull(spanControlProvider, "null cannot be cast to non-null type com.bugsnag.android.performance.controls.SpanControlProvider<kotlin.Any>");
            Object obj = spanControlProvider.get(query);
            if (obj != null) {
                return obj;
            }
        }
        return null;
    }
}
