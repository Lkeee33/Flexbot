package com.amazon.bivis.middleware.dto;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalTime;

/* JADX INFO: compiled from: LocalTimeInterval.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/bivis/middleware/dto/LocalTimeInterval;", "", "from", "Lorg/joda/time/LocalTime;", TypedValues.TransitionType.S_TO, "<init>", "(Lorg/joda/time/LocalTime;Lorg/joda/time/LocalTime;)V", "getFrom", "()Lorg/joda/time/LocalTime;", "getTo", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LocalTimeInterval {
    private final LocalTime from;
    private final LocalTime to;

    public LocalTimeInterval(LocalTime from, LocalTime to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        this.from = from;
        this.to = to;
    }

    public static /* synthetic */ LocalTimeInterval copy$default(LocalTimeInterval localTimeInterval, LocalTime localTime, LocalTime localTime2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            localTime = localTimeInterval.from;
        }
        if ((i2 & 2) != 0) {
            localTime2 = localTimeInterval.to;
        }
        return localTimeInterval.copy(localTime, localTime2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalTime getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalTime getTo() {
        return this.to;
    }

    public final LocalTimeInterval copy(LocalTime from, LocalTime to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        return new LocalTimeInterval(from, to);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalTimeInterval)) {
            return false;
        }
        LocalTimeInterval localTimeInterval = (LocalTimeInterval) other;
        return Intrinsics.areEqual(this.from, localTimeInterval.from) && Intrinsics.areEqual(this.to, localTimeInterval.to);
    }

    public final LocalTime getFrom() {
        return this.from;
    }

    public final LocalTime getTo() {
        return this.to;
    }

    public int hashCode() {
        return this.to.hashCode() + (this.from.hashCode() * 31);
    }

    public String toString() {
        return "LocalTimeInterval(from=" + this.from + ", to=" + this.to + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
