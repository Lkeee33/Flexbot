package com.withpersona.sdk2.camera;

import a.F$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraConfig.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/camera/CameraCaptureConfig;", "Landroid/os/Parcelable;", "Companion", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CameraCaptureConfig implements Parcelable {
    public static final int DEFAULT_IDEAL_CAPTURE_RESOLUTION = 1080;
    public static final int DEFAULT_MAXIMUM_CAPTURE_RESOLUTION = 1080;
    public static final int DEFAULT_MAX_FPS = 30;
    public static final int DEFAULT_MINIMUM_CAPTURE_RESOLUTION = 240;
    public static final int DEFAULT_MIN_FPS = 1;
    public static final int DEFAULT_TARGET_FPS = 30;
    public final int idealCaptureResolution;
    public final int maxFps;
    public final int maximumCaptureResolution;
    public final int minFps;
    public final int minimumCaptureResolution;
    public final int targetFps;
    public final VideoCaptureConfig videoCaptureConfig;
    public static final Parcelable.Creator<CameraCaptureConfig> CREATOR = new Creator();

    /* JADX INFO: compiled from: CameraConfig.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CameraCaptureConfig> {
        @Override // android.os.Parcelable.Creator
        public final CameraCaptureConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CameraCaptureConfig(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), VideoCaptureConfig.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final CameraCaptureConfig[] newArray(int i2) {
            return new CameraCaptureConfig[i2];
        }
    }

    public CameraCaptureConfig() {
        this(240, 1080, 1080, 1, 30, 30, new VideoCaptureConfig(0));
    }

    public CameraCaptureConfig(int i2, int i3, int i4, int i5, int i6, int i7, VideoCaptureConfig videoCaptureConfig) {
        Intrinsics.checkNotNullParameter(videoCaptureConfig, "videoCaptureConfig");
        this.minimumCaptureResolution = i2;
        this.maximumCaptureResolution = i3;
        this.idealCaptureResolution = i4;
        this.minFps = i5;
        this.targetFps = i6;
        this.maxFps = i7;
        this.videoCaptureConfig = videoCaptureConfig;
    }

    public static CameraCaptureConfig copy$default(CameraCaptureConfig cameraCaptureConfig, int i2, int i3, int i4, int i5, int i6, int i7, VideoCaptureConfig videoCaptureConfig, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i2 = cameraCaptureConfig.minimumCaptureResolution;
        }
        if ((i8 & 2) != 0) {
            i3 = cameraCaptureConfig.maximumCaptureResolution;
        }
        if ((i8 & 4) != 0) {
            i4 = cameraCaptureConfig.idealCaptureResolution;
        }
        if ((i8 & 8) != 0) {
            i5 = cameraCaptureConfig.minFps;
        }
        if ((i8 & 16) != 0) {
            i6 = cameraCaptureConfig.targetFps;
        }
        if ((i8 & 32) != 0) {
            i7 = cameraCaptureConfig.maxFps;
        }
        if ((i8 & 64) != 0) {
            videoCaptureConfig = cameraCaptureConfig.videoCaptureConfig;
        }
        VideoCaptureConfig videoCaptureConfig2 = videoCaptureConfig;
        cameraCaptureConfig.getClass();
        Intrinsics.checkNotNullParameter(videoCaptureConfig2, "videoCaptureConfig");
        int i9 = i7;
        int i10 = i6;
        int i11 = i4;
        return new CameraCaptureConfig(i2, i3, i11, i5, i10, i9, videoCaptureConfig2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraCaptureConfig)) {
            return false;
        }
        CameraCaptureConfig cameraCaptureConfig = (CameraCaptureConfig) obj;
        return this.minimumCaptureResolution == cameraCaptureConfig.minimumCaptureResolution && this.maximumCaptureResolution == cameraCaptureConfig.maximumCaptureResolution && this.idealCaptureResolution == cameraCaptureConfig.idealCaptureResolution && this.minFps == cameraCaptureConfig.minFps && this.targetFps == cameraCaptureConfig.targetFps && this.maxFps == cameraCaptureConfig.maxFps && Intrinsics.areEqual(this.videoCaptureConfig, cameraCaptureConfig.videoCaptureConfig);
    }

    public final int hashCode() {
        return this.videoCaptureConfig.hashCode() + F$$ExternalSyntheticOutline0.m(this.maxFps, F$$ExternalSyntheticOutline0.m(this.targetFps, F$$ExternalSyntheticOutline0.m(this.minFps, F$$ExternalSyntheticOutline0.m(this.idealCaptureResolution, F$$ExternalSyntheticOutline0.m(this.maximumCaptureResolution, Integer.hashCode(this.minimumCaptureResolution) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("CameraCaptureConfig(minimumCaptureResolution=", this.minimumCaptureResolution, ", maximumCaptureResolution=", this.maximumCaptureResolution, ", idealCaptureResolution=");
        MetricSchema$$ExternalSyntheticOutline1.m(this.idealCaptureResolution, this.minFps, ", minFps=", ", targetFps=", sbM);
        MetricSchema$$ExternalSyntheticOutline1.m(this.targetFps, this.maxFps, ", maxFps=", ", videoCaptureConfig=", sbM);
        sbM.append(this.videoCaptureConfig);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.minimumCaptureResolution);
        dest.writeInt(this.maximumCaptureResolution);
        dest.writeInt(this.idealCaptureResolution);
        dest.writeInt(this.minFps);
        dest.writeInt(this.targetFps);
        dest.writeInt(this.maxFps);
        this.videoCaptureConfig.writeToParcel(dest, i2);
    }
}
