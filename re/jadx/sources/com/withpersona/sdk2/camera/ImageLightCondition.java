package com.withpersona.sdk2.camera;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GovernmentIdFeed.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/camera/ImageLightCondition;", "Landroid/os/Parcelable;", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ImageLightCondition implements Parcelable {
    public static final Parcelable.Creator<ImageLightCondition> CREATOR = new Creator();
    public final double lowHighContrast;
    public final double luminosity;
    public final double rmsContrast;
    public final int sampleSize;

    /* JADX INFO: compiled from: GovernmentIdFeed.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ImageLightCondition> {
        @Override // android.os.Parcelable.Creator
        public final ImageLightCondition createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ImageLightCondition(parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final ImageLightCondition[] newArray(int i2) {
            return new ImageLightCondition[i2];
        }
    }

    public ImageLightCondition(double d2, double d3, double d4, int i2) {
        this.luminosity = d2;
        this.rmsContrast = d3;
        this.lowHighContrast = d4;
        this.sampleSize = i2;
    }

    public static ImageLightCondition copy$default(ImageLightCondition imageLightCondition, double d2, double d3, double d4, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            d2 = imageLightCondition.luminosity;
        }
        double d5 = d2;
        if ((i3 & 2) != 0) {
            d3 = imageLightCondition.rmsContrast;
        }
        double d6 = d3;
        if ((i3 & 4) != 0) {
            d4 = imageLightCondition.lowHighContrast;
        }
        double d7 = d4;
        if ((i3 & 8) != 0) {
            i2 = imageLightCondition.sampleSize;
        }
        imageLightCondition.getClass();
        return new ImageLightCondition(d5, d6, d7, i2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageLightCondition)) {
            return false;
        }
        ImageLightCondition imageLightCondition = (ImageLightCondition) obj;
        return Double.compare(this.luminosity, imageLightCondition.luminosity) == 0 && Double.compare(this.rmsContrast, imageLightCondition.rmsContrast) == 0 && Double.compare(this.lowHighContrast, imageLightCondition.lowHighContrast) == 0 && this.sampleSize == imageLightCondition.sampleSize;
    }

    public final int hashCode() {
        return Integer.hashCode(this.sampleSize) + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.lowHighContrast, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.rmsContrast, Double.hashCode(this.luminosity) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(this.luminosity, "ImageLightCondition(luminosity=", ", rmsContrast=");
        sbM.append(this.rmsContrast);
        FtsTableInfo$$ExternalSyntheticOutline0.m(this.lowHighContrast, ", lowHighContrast=", ", sampleSize=", sbM);
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.sampleSize, sbM);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeDouble(this.luminosity);
        dest.writeDouble(this.rmsContrast);
        dest.writeDouble(this.lowHighContrast);
        dest.writeInt(this.sampleSize);
    }
}
