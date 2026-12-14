package com.withpersona.sdk2.inquiry.selfie;

import a.F$$ExternalSyntheticOutline1;
import a.J$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoseConfig.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/selfie/PoseConfig;", "Landroid/os/Parcelable;", "Companion", "selfie_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PoseConfig implements Parcelable {
    public static final Parcelable.Creator<PoseConfig> CREATOR = new Creator();

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final PoseConfig Default;
    public final boolean allowReview;
    public final boolean autoCaptureEnabled;
    public final long manualCaptureDelayMs;
    public final boolean manualCaptureEnabled;

    /* JADX INFO: compiled from: PoseConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/selfie/PoseConfig$Companion;", "", "<init>", "()V", "selfie_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: PoseConfig.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PoseConfig> {
        @Override // android.os.Parcelable.Creator
        public final PoseConfig createFromParcel(Parcel parcel) {
            boolean z2;
            boolean z3;
            boolean z4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z5 = parcel.readInt() != 0;
            if (parcel.readInt() != 0) {
                z2 = false;
                z3 = true;
                z4 = true;
            } else {
                z2 = false;
                z3 = false;
                z4 = true;
            }
            long j2 = parcel.readLong();
            if (parcel.readInt() == 0) {
                z4 = z2;
            }
            return new PoseConfig(j2, z5, z3, z4);
        }

        @Override // android.os.Parcelable.Creator
        public final PoseConfig[] newArray(int i2) {
            return new PoseConfig[i2];
        }
    }

    static {
        int i2 = 0;
        INSTANCE = new Companion(i2);
        Default = new PoseConfig(i2);
    }

    public PoseConfig() {
        this(0);
    }

    public /* synthetic */ PoseConfig(int i2) {
        this(8000L, false, true, true);
    }

    public PoseConfig(long j2, boolean z2, boolean z3, boolean z4) {
        this.allowReview = z2;
        this.manualCaptureEnabled = z3;
        this.manualCaptureDelayMs = j2;
        this.autoCaptureEnabled = z4;
    }

    public static PoseConfig copy$default(PoseConfig poseConfig, boolean z2, boolean z3, long j2, boolean z4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = poseConfig.allowReview;
        }
        if ((i2 & 2) != 0) {
            z3 = poseConfig.manualCaptureEnabled;
        }
        if ((i2 & 4) != 0) {
            j2 = poseConfig.manualCaptureDelayMs;
        }
        if ((i2 & 8) != 0) {
            z4 = poseConfig.autoCaptureEnabled;
        }
        boolean z5 = z4;
        poseConfig.getClass();
        return new PoseConfig(j2, z2, z3, z5);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoseConfig)) {
            return false;
        }
        PoseConfig poseConfig = (PoseConfig) obj;
        return this.allowReview == poseConfig.allowReview && this.manualCaptureEnabled == poseConfig.manualCaptureEnabled && this.manualCaptureDelayMs == poseConfig.manualCaptureDelayMs && this.autoCaptureEnabled == poseConfig.autoCaptureEnabled;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.autoCaptureEnabled) + F$$ExternalSyntheticOutline1.m(J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.allowReview) * 31, 31, this.manualCaptureEnabled), 31, this.manualCaptureDelayMs);
    }

    public final String toString() {
        StringBuilder sbM = SavedStateReader$$ExternalSyntheticOutline0.m("PoseConfig(allowReview=", ", manualCaptureEnabled=", ", manualCaptureDelayMs=", this.allowReview, this.manualCaptureEnabled);
        sbM.append(this.manualCaptureDelayMs);
        sbM.append(", autoCaptureEnabled=");
        sbM.append(this.autoCaptureEnabled);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.allowReview ? 1 : 0);
        dest.writeInt(this.manualCaptureEnabled ? 1 : 0);
        dest.writeLong(this.manualCaptureDelayMs);
        dest.writeInt(this.autoCaptureEnabled ? 1 : 0);
    }
}
