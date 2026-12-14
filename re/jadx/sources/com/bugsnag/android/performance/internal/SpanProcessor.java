package com.bugsnag.android.performance.internal;

import androidx.annotation.RestrictTo;
import com.bugsnag.android.performance.Span;

/* JADX INFO: compiled from: SpanProcessor.kt */
/* JADX INFO: loaded from: classes27.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface SpanProcessor {
    void onEnd(Span span);
}
