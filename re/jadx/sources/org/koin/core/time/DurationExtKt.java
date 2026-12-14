package org.koin.core.time;

import kotlin.time.Duration;

/* JADX INFO: compiled from: DurationExt.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class DurationExtKt {
    /* JADX INFO: renamed from: getInMs-LRDsOJo, reason: not valid java name */
    public static final double m23224getInMsLRDsOJo(long j2) {
        return Duration.m22787getInWholeMicrosecondsimpl(j2) / 1000.0d;
    }
}
