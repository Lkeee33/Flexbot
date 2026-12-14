package com.scandit.datacapture.core.internal.module.source.api2;

import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes19.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ U f6481a = new U();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f6482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f6483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f6484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f6485e;

    static {
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        f6482b = DurationKt.toDuration(1000L, durationUnit);
        f6483c = DurationKt.toDuration(2000L, durationUnit);
        f6484d = DurationKt.toDuration(500L, durationUnit);
        f6485e = DurationKt.toDuration(250L, durationUnit);
    }
}
