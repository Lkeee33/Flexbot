package com.withpersona.sdk2.inquiry.selfie.pose;

import a.J$$ExternalSyntheticOutline0;
import a.L$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.camera.selfie.Pose;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoseInfo.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/selfie/pose/PoseInfo;", "Landroid/os/Parcelable;", "selfie_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PoseInfo implements Parcelable {
    public static final Parcelable.Creator<PoseInfo> CREATOR = new Creator();
    public final int index;
    public final boolean isLast;
    public final Pose pose;
    public final String token;

    /* JADX INFO: compiled from: PoseInfo.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PoseInfo> {
        @Override // android.os.Parcelable.Creator
        public final PoseInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PoseInfo(parcel.readInt(), Pose.valueOf(parcel.readString()), parcel.readInt() != 0, parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final PoseInfo[] newArray(int i2) {
            return new PoseInfo[i2];
        }
    }

    public PoseInfo(int i2, Pose pose, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(pose, "pose");
        this.index = i2;
        this.pose = pose;
        this.isLast = z2;
        this.token = str;
    }

    public static PoseInfo copy$default(PoseInfo poseInfo, int i2, Pose pose, boolean z2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = poseInfo.index;
        }
        if ((i3 & 2) != 0) {
            pose = poseInfo.pose;
        }
        if ((i3 & 4) != 0) {
            z2 = poseInfo.isLast;
        }
        if ((i3 & 8) != 0) {
            str = poseInfo.token;
        }
        poseInfo.getClass();
        Intrinsics.checkNotNullParameter(pose, "pose");
        return new PoseInfo(i2, pose, z2, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoseInfo)) {
            return false;
        }
        PoseInfo poseInfo = (PoseInfo) obj;
        return this.index == poseInfo.index && this.pose == poseInfo.pose && this.isLast == poseInfo.isLast && Intrinsics.areEqual(this.token, poseInfo.token);
    }

    public final int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m((this.pose.hashCode() + (Integer.hashCode(this.index) * 31)) * 31, 31, this.isLast);
        String str = this.token;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PoseInfo(index=");
        sb.append(this.index);
        sb.append(", pose=");
        sb.append(this.pose);
        sb.append(", isLast=");
        return L$$ExternalSyntheticOutline0.m(", token=", this.token, CrashDetailKeys.CLOSED_PARENTHESIS, sb, this.isLast);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.index);
        dest.writeString(this.pose.name());
        dest.writeInt(this.isLast ? 1 : 0);
        dest.writeString(this.token);
    }
}
