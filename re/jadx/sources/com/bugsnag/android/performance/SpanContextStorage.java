package com.bugsnag.android.performance;

import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: SpanContext.kt */
/* JADX INFO: loaded from: classes27.dex */
public interface SpanContextStorage {
    void attach(SpanContext spanContext);

    void clear();

    void detach(SpanContext spanContext);

    SpanContext getCurrentContext();

    Sequence<SpanContext> getCurrentStack();
}
