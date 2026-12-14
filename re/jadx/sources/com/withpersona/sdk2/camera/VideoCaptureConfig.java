package com.withpersona.sdk2.camera;

import a.F$$ExternalSyntheticOutline1;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.driversafety.enforcement.models.EnforcementSummary$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.gateway.EesSyncManager$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: CameraConfig.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/camera/VideoCaptureConfig;", "Landroid/os/Parcelable;", "Companion", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VideoCaptureConfig implements Parcelable {
    public static final long DEFAULT_CHUNK_INTERVAL_MS = 2000;
    public static final long DEFAULT_MAX_DURATION_MS = 120000;
    public final List<BitrateLadderEntry> bitrateLadder;
    public final long chunkIntervalMs;
    public final long maxDurationMs;
    public static final Parcelable.Creator<VideoCaptureConfig> CREATOR = new Creator();

    /* JADX INFO: compiled from: CameraConfig.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<VideoCaptureConfig> {
        @Override // android.os.Parcelable.Creator
        public final VideoCaptureConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            long j2 = parcel.readLong();
            long j3 = parcel.readLong();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iM = 0;
            while (iM != i2) {
                iM = EesSyncManager$$ExternalSyntheticLambda0.m(BitrateLadderEntry.CREATOR, parcel, arrayList, iM, 1);
            }
            return new VideoCaptureConfig(j2, j3, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final VideoCaptureConfig[] newArray(int i2) {
            return new VideoCaptureConfig[i2];
        }
    }

    public VideoCaptureConfig() {
        this(0);
    }

    public /* synthetic */ VideoCaptureConfig(int i2) {
        this(2000L, 120000L, CollectionsKt__CollectionsKt.emptyList());
    }

    public VideoCaptureConfig(long j2, long j3, List<BitrateLadderEntry> bitrateLadder) {
        Intrinsics.checkNotNullParameter(bitrateLadder, "bitrateLadder");
        this.chunkIntervalMs = j2;
        this.maxDurationMs = j3;
        this.bitrateLadder = bitrateLadder;
    }

    public static VideoCaptureConfig copy$default(VideoCaptureConfig videoCaptureConfig, long j2, long j3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = videoCaptureConfig.chunkIntervalMs;
        }
        long j4 = j2;
        if ((i2 & 2) != 0) {
            j3 = videoCaptureConfig.maxDurationMs;
        }
        long j5 = j3;
        if ((i2 & 4) != 0) {
            list = videoCaptureConfig.bitrateLadder;
        }
        List bitrateLadder = list;
        videoCaptureConfig.getClass();
        Intrinsics.checkNotNullParameter(bitrateLadder, "bitrateLadder");
        return new VideoCaptureConfig(j4, j5, bitrateLadder);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoCaptureConfig)) {
            return false;
        }
        VideoCaptureConfig videoCaptureConfig = (VideoCaptureConfig) obj;
        return this.chunkIntervalMs == videoCaptureConfig.chunkIntervalMs && this.maxDurationMs == videoCaptureConfig.maxDurationMs && Intrinsics.areEqual(this.bitrateLadder, videoCaptureConfig.bitrateLadder);
    }

    public final int hashCode() {
        return this.bitrateLadder.hashCode() + F$$ExternalSyntheticOutline1.m(Long.hashCode(this.chunkIntervalMs) * 31, 31, this.maxDurationMs);
    }

    public final String toString() {
        StringBuilder sbM = CCMParameters$$ExternalSyntheticOutline0.m(this.chunkIntervalMs, "VideoCaptureConfig(chunkIntervalMs=", ", maxDurationMs=");
        sbM.append(this.maxDurationMs);
        sbM.append(", bitrateLadder=");
        sbM.append(this.bitrateLadder);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.chunkIntervalMs);
        dest.writeLong(this.maxDurationMs);
        Iterator itM = EnforcementSummary$$ExternalSyntheticOutline0.m(this.bitrateLadder, dest);
        while (itM.hasNext()) {
            ((BitrateLadderEntry) itM.next()).writeToParcel(dest, i2);
        }
    }
}
