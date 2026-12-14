package com.bugsnag.android.performance.controls;

/* JADX INFO: compiled from: SpanControlProvider.kt */
/* JADX INFO: loaded from: classes27.dex */
public interface SpanControlProvider<C> {
    <Q extends SpanQuery<? extends C>> C get(Q q2);
}
