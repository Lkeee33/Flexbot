package com.bugsnag.android.performance.internal.context;

import androidx.annotation.RestrictTo;
import com.bugsnag.android.performance.SpanContext;
import com.bugsnag.android.performance.SpanContextStorage;
import com.bugsnag.android.performance.internal.SpanContextStack;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: ThreadLocalSpanContextStorage.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/bugsnag/android/performance/internal/context/ThreadLocalSpanContextStorage;", "", "<init>", "()V", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class ThreadLocalSpanContextStorage implements SpanContextStorage {
    public final ThreadLocalSpanContextStorage$threadLocal$1 threadLocal = new ThreadLocal<SpanContextStorage>() { // from class: com.bugsnag.android.performance.internal.context.ThreadLocalSpanContextStorage$threadLocal$1
        @Override // java.lang.ThreadLocal
        public final SpanContextStorage initialValue() {
            return new SpanContextStack(null);
        }
    };

    @Override // com.bugsnag.android.performance.SpanContextStorage
    public final void attach(SpanContext spanContext) {
        Intrinsics.checkNotNullParameter(spanContext, "spanContext");
        getContextStack().attach(spanContext);
    }

    @Override // com.bugsnag.android.performance.SpanContextStorage
    public final void clear() {
        getContextStack().clear();
    }

    @Override // com.bugsnag.android.performance.SpanContextStorage
    public final void detach(SpanContext spanContext) {
        Intrinsics.checkNotNullParameter(spanContext, "spanContext");
        getContextStack().detach(spanContext);
    }

    public final SpanContextStorage getContextStack() {
        SpanContextStorage spanContextStorage = get();
        Intrinsics.checkNotNull(spanContextStorage, "null cannot be cast to non-null type com.bugsnag.android.performance.SpanContextStorage");
        return spanContextStorage;
    }

    @Override // com.bugsnag.android.performance.SpanContextStorage
    public final SpanContext getCurrentContext() {
        return getContextStack().getCurrentContext();
    }

    @Override // com.bugsnag.android.performance.SpanContextStorage
    public final Sequence<SpanContext> getCurrentStack() {
        return getContextStack().getCurrentStack();
    }
}
