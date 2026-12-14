package com.scandit.datacapture.core.time;

import kotlin.jvm.JvmStatic;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes19.dex */
public final class TimeInterval {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7385a;

    public static final class Companion {
        @JvmStatic
        public static TimeInterval millis(long j2) {
            Duration.Companion companion = Duration.Companion;
            return new TimeInterval(DurationKt.toDuration(j2, DurationUnit.MILLISECONDS));
        }

        @JvmStatic
        public static TimeInterval seconds(float f2) {
            Duration.Companion companion = Duration.Companion;
            return new TimeInterval(DurationKt.toDuration((long) (f2 * 1000.0f), DurationUnit.MILLISECONDS));
        }
    }

    public TimeInterval(long j2) {
        this.f7385a = j2;
    }

    @JvmStatic
    public static final TimeInterval millis(long j2) {
        Companion.getClass();
        return Companion.millis(j2);
    }

    @JvmStatic
    public static final TimeInterval seconds(float f2) {
        Companion.getClass();
        return Companion.seconds(f2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeInterval)) {
            return false;
        }
        return Duration.m22782equalsimpl0(this.f7385a, ((TimeInterval) obj).f7385a);
    }

    public final int hashCode() {
        return Duration.m22798hashCodeimpl(this.f7385a);
    }

    public final String toString() {
        return "TimeInterval{duration=" + ((Object) Duration.m22817toStringimpl(this.f7385a)) + AbstractJsonLexerKt.END_OBJ;
    }
}
