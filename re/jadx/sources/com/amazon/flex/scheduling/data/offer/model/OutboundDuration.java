package com.amazon.flex.scheduling.data.offer.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Offer.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J$\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0011R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/OutboundDuration;", "Landroid/os/Parcelable;", "earlyCompletionTime", "", "expectedCompletionTime", "<init>", "(Ljava/lang/Long;J)V", "getEarlyCompletionTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getExpectedCompletionTime", "()J", "component1", "component2", "copy", "(Ljava/lang/Long;J)Lcom/amazon/flex/scheduling/data/offer/model/OutboundDuration;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OutboundDuration implements Parcelable {
    private final Long earlyCompletionTime;
    private final long expectedCompletionTime;
    public static final Parcelable.Creator<OutboundDuration> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Offer.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OutboundDuration> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OutboundDuration createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OutboundDuration(parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OutboundDuration[] newArray(int i2) {
            return new OutboundDuration[i2];
        }
    }

    public OutboundDuration(Long l2, long j2) {
        this.earlyCompletionTime = l2;
        this.expectedCompletionTime = j2;
    }

    public static /* synthetic */ OutboundDuration copy$default(OutboundDuration outboundDuration, Long l2, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            l2 = outboundDuration.earlyCompletionTime;
        }
        if ((i2 & 2) != 0) {
            j2 = outboundDuration.expectedCompletionTime;
        }
        return outboundDuration.copy(l2, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getEarlyCompletionTime() {
        return this.earlyCompletionTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getExpectedCompletionTime() {
        return this.expectedCompletionTime;
    }

    public final OutboundDuration copy(Long earlyCompletionTime, long expectedCompletionTime) {
        return new OutboundDuration(earlyCompletionTime, expectedCompletionTime);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OutboundDuration)) {
            return false;
        }
        OutboundDuration outboundDuration = (OutboundDuration) other;
        return Intrinsics.areEqual(this.earlyCompletionTime, outboundDuration.earlyCompletionTime) && this.expectedCompletionTime == outboundDuration.expectedCompletionTime;
    }

    public final Long getEarlyCompletionTime() {
        return this.earlyCompletionTime;
    }

    public final long getExpectedCompletionTime() {
        return this.expectedCompletionTime;
    }

    public int hashCode() {
        Long l2 = this.earlyCompletionTime;
        return Long.hashCode(this.expectedCompletionTime) + ((l2 == null ? 0 : l2.hashCode()) * 31);
    }

    public String toString() {
        return "OutboundDuration(earlyCompletionTime=" + this.earlyCompletionTime + ", expectedCompletionTime=" + this.expectedCompletionTime + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Long l2 = this.earlyCompletionTime;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
        dest.writeLong(this.expectedCompletionTime);
    }
}
