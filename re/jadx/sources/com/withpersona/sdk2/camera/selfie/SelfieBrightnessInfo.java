package com.withpersona.sdk2.camera.selfie;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfieBrightnessInfo.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/camera/selfie/SelfieBrightnessInfo;", "Landroid/os/Parcelable;", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SelfieBrightnessInfo implements Parcelable {
    public static final Parcelable.Creator<SelfieBrightnessInfo> CREATOR = new Creator();
    public final Float[] averageBrightness3x3;

    /* JADX INFO: compiled from: SelfieBrightnessInfo.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SelfieBrightnessInfo> {
        @Override // android.os.Parcelable.Creator
        public final SelfieBrightnessInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i2 = parcel.readInt();
            Float[] fArr = new Float[i2];
            for (int i3 = 0; i3 != i2; i3++) {
                fArr[i3] = Float.valueOf(parcel.readFloat());
            }
            return new SelfieBrightnessInfo(fArr);
        }

        @Override // android.os.Parcelable.Creator
        public final SelfieBrightnessInfo[] newArray(int i2) {
            return new SelfieBrightnessInfo[i2];
        }
    }

    public SelfieBrightnessInfo() {
        this(0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SelfieBrightnessInfo(int i2) {
        Float[] fArr = new Float[9];
        for (int i3 = 0; i3 < 9; i3++) {
            fArr[i3] = Float.valueOf(0.0f);
        }
        this(fArr);
    }

    public SelfieBrightnessInfo(Float[] averageBrightness3x3) {
        Intrinsics.checkNotNullParameter(averageBrightness3x3, "averageBrightness3x3");
        this.averageBrightness3x3 = averageBrightness3x3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final float getBottomBrightness() {
        Float[] fArr = this.averageBrightness3x3;
        return (((fArr[8].floatValue() + fArr[6].floatValue()) * 0.5f) + (fArr[7].floatValue() * 2.0f)) / 3;
    }

    public final float getLeftBrightness() {
        Float[] fArr = this.averageBrightness3x3;
        return (((fArr[6].floatValue() + fArr[0].floatValue()) * 0.5f) + (fArr[3].floatValue() * 2.0f)) / 3;
    }

    public final float getRightBrightness() {
        Float[] fArr = this.averageBrightness3x3;
        return (((fArr[8].floatValue() + fArr[2].floatValue()) * 0.5f) + (fArr[5].floatValue() * 2.0f)) / 3;
    }

    public final float getTopBrightness() {
        Float[] fArr = this.averageBrightness3x3;
        return (((fArr[2].floatValue() + fArr[0].floatValue()) * 0.5f) + (fArr[1].floatValue() * 2.0f)) / 3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Float[] fArr = this.averageBrightness3x3;
        int length = fArr.length;
        dest.writeInt(length);
        for (int i3 = 0; i3 != length; i3++) {
            dest.writeFloat(fArr[i3].floatValue());
        }
    }
}
