package com.withpersona.sdk2.inquiry.network.dto.selfie;

import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoseConfig.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/selfie/PoseConfig;", "", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PoseConfig {
    public final Boolean allowReview;
    public final Boolean autoCaptureEnabled;
    public final Long manualCaptureDelayMs;
    public final Boolean manualCaptureEnabled;
    public final String pose;

    public PoseConfig(String str, Boolean bool, Boolean bool2, Long l2, Boolean bool3) {
        this.pose = str;
        this.allowReview = bool;
        this.manualCaptureEnabled = bool2;
        this.manualCaptureDelayMs = l2;
        this.autoCaptureEnabled = bool3;
    }

    public static PoseConfig copy$default(PoseConfig poseConfig, String str, Boolean bool, Boolean bool2, Long l2, Boolean bool3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = poseConfig.pose;
        }
        if ((i2 & 2) != 0) {
            bool = poseConfig.allowReview;
        }
        if ((i2 & 4) != 0) {
            bool2 = poseConfig.manualCaptureEnabled;
        }
        if ((i2 & 8) != 0) {
            l2 = poseConfig.manualCaptureDelayMs;
        }
        if ((i2 & 16) != 0) {
            bool3 = poseConfig.autoCaptureEnabled;
        }
        Boolean bool4 = bool3;
        poseConfig.getClass();
        Boolean bool5 = bool2;
        return new PoseConfig(str, bool, bool5, l2, bool4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoseConfig)) {
            return false;
        }
        PoseConfig poseConfig = (PoseConfig) obj;
        return Intrinsics.areEqual(this.pose, poseConfig.pose) && Intrinsics.areEqual(this.allowReview, poseConfig.allowReview) && Intrinsics.areEqual(this.manualCaptureEnabled, poseConfig.manualCaptureEnabled) && Intrinsics.areEqual(this.manualCaptureDelayMs, poseConfig.manualCaptureDelayMs) && Intrinsics.areEqual(this.autoCaptureEnabled, poseConfig.autoCaptureEnabled);
    }

    public final int hashCode() {
        String str = this.pose;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.allowReview;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.manualCaptureEnabled;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Long l2 = this.manualCaptureDelayMs;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool3 = this.autoCaptureEnabled;
        return iHashCode4 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PoseConfig(pose=");
        sb.append(this.pose);
        sb.append(", allowReview=");
        sb.append(this.allowReview);
        sb.append(", manualCaptureEnabled=");
        sb.append(this.manualCaptureEnabled);
        sb.append(", manualCaptureDelayMs=");
        sb.append(this.manualCaptureDelayMs);
        sb.append(", autoCaptureEnabled=");
        return IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(sb, this.autoCaptureEnabled, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
