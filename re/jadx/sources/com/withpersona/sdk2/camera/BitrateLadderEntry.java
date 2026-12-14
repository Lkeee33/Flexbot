package com.withpersona.sdk2.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: CameraConfig.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/camera/BitrateLadderEntry;", "Landroid/os/Parcelable;", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BitrateLadderEntry implements Parcelable {
    public static final Parcelable.Creator<BitrateLadderEntry> CREATOR = new Creator();
    public final int resolution;
    public final int videoBitrateBps;

    /* JADX INFO: compiled from: CameraConfig.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BitrateLadderEntry> {
        @Override // android.os.Parcelable.Creator
        public final BitrateLadderEntry createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BitrateLadderEntry(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final BitrateLadderEntry[] newArray(int i2) {
            return new BitrateLadderEntry[i2];
        }
    }

    public BitrateLadderEntry(int i2, int i3) {
        this.resolution = i2;
        this.videoBitrateBps = i3;
    }

    public static BitrateLadderEntry copy$default(BitrateLadderEntry bitrateLadderEntry, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = bitrateLadderEntry.resolution;
        }
        if ((i4 & 2) != 0) {
            i3 = bitrateLadderEntry.videoBitrateBps;
        }
        bitrateLadderEntry.getClass();
        return new BitrateLadderEntry(i2, i3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BitrateLadderEntry)) {
            return false;
        }
        BitrateLadderEntry bitrateLadderEntry = (BitrateLadderEntry) obj;
        return this.resolution == bitrateLadderEntry.resolution && this.videoBitrateBps == bitrateLadderEntry.videoBitrateBps;
    }

    public final int hashCode() {
        return Integer.hashCode(this.videoBitrateBps) + (Integer.hashCode(this.resolution) * 31);
    }

    public final String toString() {
        return ExternalValue$$ExternalSyntheticOutline0.m("BitrateLadderEntry(resolution=", this.resolution, ", videoBitrateBps=", this.videoBitrateBps, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.resolution);
        dest.writeInt(this.videoBitrateBps);
    }
}
