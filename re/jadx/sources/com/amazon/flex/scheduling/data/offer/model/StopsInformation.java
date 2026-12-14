package com.amazon.flex.scheduling.data.offer.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.driversafety.enforcement.models.EnforcementMetadata$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Offer.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J$\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0006\u0010\u0010\u001a\u00020\u0003J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0003R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/StopsInformation;", "Landroid/os/Parcelable;", "minStops", "", "maxStops", "<init>", "(Ljava/lang/Integer;I)V", "getMinStops", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxStops", "()I", "component1", "component2", "copy", "(Ljava/lang/Integer;I)Lcom/amazon/flex/scheduling/data/offer/model/StopsInformation;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StopsInformation implements Parcelable {
    private final int maxStops;
    private final Integer minStops;
    public static final Parcelable.Creator<StopsInformation> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Offer.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StopsInformation> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StopsInformation createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StopsInformation(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StopsInformation[] newArray(int i2) {
            return new StopsInformation[i2];
        }
    }

    public StopsInformation(Integer num, int i2) {
        this.minStops = num;
        this.maxStops = i2;
    }

    public static /* synthetic */ StopsInformation copy$default(StopsInformation stopsInformation, Integer num, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            num = stopsInformation.minStops;
        }
        if ((i3 & 2) != 0) {
            i2 = stopsInformation.maxStops;
        }
        return stopsInformation.copy(num, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getMinStops() {
        return this.minStops;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMaxStops() {
        return this.maxStops;
    }

    public final StopsInformation copy(Integer minStops, int maxStops) {
        return new StopsInformation(minStops, maxStops);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StopsInformation)) {
            return false;
        }
        StopsInformation stopsInformation = (StopsInformation) other;
        return Intrinsics.areEqual(this.minStops, stopsInformation.minStops) && this.maxStops == stopsInformation.maxStops;
    }

    public final int getMaxStops() {
        return this.maxStops;
    }

    public final Integer getMinStops() {
        return this.minStops;
    }

    public int hashCode() {
        Integer num = this.minStops;
        return Integer.hashCode(this.maxStops) + ((num == null ? 0 : num.hashCode()) * 31);
    }

    public String toString() {
        return "StopsInformation(minStops=" + this.minStops + ", maxStops=" + this.maxStops + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.minStops;
        if (num == null) {
            dest.writeInt(0);
        } else {
            EnforcementMetadata$$ExternalSyntheticOutline0.m(dest, 1, num);
        }
        dest.writeInt(this.maxStops);
    }
}
