package com.scandit.datacapture.core.common.feedback;

import com.scandit.datacapture.core.time.TimeInterval;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/scandit/datacapture/core/common/feedback/Vibration;", "", "<init>", "()V", "Companion", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public class Vibration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    public static final int DEFAULT_AMPLITUDE = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TimeInterval f5865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5866b;

    public static final class Companion {
    }

    public Vibration() {
        TimeInterval.Companion.getClass();
        this.f5865a = TimeInterval.Companion.millis(300L);
        this.f5866b = -1;
    }

    @JvmStatic
    public static final Vibration defaultVibration() {
        INSTANCE.getClass();
        return new Vibration();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.scandit.datacapture.core.common.feedback.Vibration");
        Vibration vibration = (Vibration) obj;
        return Intrinsics.areEqual(this.f5865a, vibration.f5865a) && this.f5866b == vibration.f5866b && Intrinsics.areEqual(this.f5865a, vibration.f5865a);
    }

    public int hashCode() {
        return (Duration.m22798hashCodeimpl(this.f5865a.f7385a) * 31) + this.f5866b;
    }
}
