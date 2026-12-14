package com.scandit.datacapture.id.data;

import a.F$$ExternalSyntheticOutline0;
import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import kotlin.Metadata;

/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/scandit/datacapture/id/data/Duration;", "", "Companion", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class Duration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public final int days;
    public final int months;
    public final int years;

    /* JADX INFO: compiled from: Duration.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/id/data/Duration$Companion;", "", "<init>", "()V", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public Duration() {
        this(0, 0, 0);
    }

    public Duration(int i2, int i3, int i4) {
        this.days = i2;
        this.months = i3;
        this.years = i4;
    }

    public static Duration copy$default(Duration duration, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = duration.days;
        }
        if ((i5 & 2) != 0) {
            i3 = duration.months;
        }
        if ((i5 & 4) != 0) {
            i4 = duration.years;
        }
        duration.getClass();
        return new Duration(i2, i3, i4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Duration)) {
            return false;
        }
        Duration duration = (Duration) obj;
        return this.days == duration.days && this.months == duration.months && this.years == duration.years;
    }

    public final int hashCode() {
        return Integer.hashCode(this.years) + F$$ExternalSyntheticOutline0.m(this.months, Integer.hashCode(this.days) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Duration(days=");
        sb.append(this.days);
        sb.append(", months=");
        sb.append(this.months);
        sb.append(", years=");
        return SieveCache$$ExternalSyntheticOutline0.m(sb, this.years, ')');
    }
}
