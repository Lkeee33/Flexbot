package com.withpersona.sdk2.camera;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Size;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraProperties.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/camera/CameraProperties;", "Landroid/os/Parcelable;", "FacingMode", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CameraProperties implements Parcelable {
    public static final Parcelable.Creator<CameraProperties> CREATOR = new Creator();
    public final FacingMode facingMode;
    public final int frameRate;
    public final String label;
    public final int rotation;
    public final Size size;

    /* JADX INFO: compiled from: CameraProperties.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CameraProperties> {
        @Override // android.os.Parcelable.Creator
        public final CameraProperties createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CameraProperties(parcel.readString(), FacingMode.valueOf(parcel.readString()), parcel.readSize(), parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final CameraProperties[] newArray(int i2) {
            return new CameraProperties[i2];
        }
    }

    /* JADX INFO: compiled from: CameraProperties.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/withpersona/sdk2/camera/CameraProperties$FacingMode;", "", "<init>", "(Ljava/lang/String;I)V", "User", "Environment", "Unknown", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum FacingMode {
        User,
        Environment,
        Unknown;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<FacingMode> getEntries() {
            return $ENTRIES;
        }
    }

    public CameraProperties() {
        this(null, null, null, 0, 31, 0);
    }

    public CameraProperties(String label, FacingMode facingMode, Size size, int i2, int i3) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(facingMode, "facingMode");
        Intrinsics.checkNotNullParameter(size, "size");
        this.label = label;
        this.facingMode = facingMode;
        this.size = size;
        this.frameRate = i2;
        this.rotation = i3;
    }

    public /* synthetic */ CameraProperties(String str, FacingMode facingMode, Size size, int i2, int i3, int i4) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? FacingMode.Unknown : facingMode, (i3 & 4) != 0 ? new Size(0, 0) : size, (i3 & 8) != 0 ? 0 : i2, 0);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final double getAspectRatio() {
        Size size = this.size;
        if (size.getHeight() == 0) {
            return 0.0d;
        }
        return ((double) size.getWidth()) / ((double) size.getHeight());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.label);
        dest.writeString(this.facingMode.name());
        dest.writeSize(this.size);
        dest.writeInt(this.frameRate);
        dest.writeInt(this.rotation);
    }
}
