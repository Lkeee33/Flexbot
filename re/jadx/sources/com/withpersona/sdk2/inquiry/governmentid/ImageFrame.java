package com.withpersona.sdk2.inquiry.governmentid;

import a.Q$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import android.webkit.MimeTypeMap;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GovernmentId.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/ImageFrame;", "Lcom/withpersona/sdk2/inquiry/governmentid/Frame;", "government-id_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ImageFrame implements Frame {
    public static final Parcelable.Creator<ImageFrame> CREATOR = new Creator();
    public final String absoluteFilePath;
    public final String mimeType;

    /* JADX INFO: compiled from: GovernmentId.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ImageFrame> {
        @Override // android.os.Parcelable.Creator
        public final ImageFrame createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ImageFrame(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final ImageFrame[] newArray(int i2) {
            return new ImageFrame[i2];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ImageFrame(String str) {
        String mimeTypeFromExtension;
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        this(str, (fileExtensionFromUrl == null || (mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl)) == null) ? "image/*" : mimeTypeFromExtension);
    }

    public ImageFrame(String absoluteFilePath, String mimeType) {
        Intrinsics.checkNotNullParameter(absoluteFilePath, "absoluteFilePath");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        this.absoluteFilePath = absoluteFilePath;
        this.mimeType = mimeType;
    }

    public static ImageFrame copy$default(ImageFrame imageFrame, String absoluteFilePath, String mimeType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            absoluteFilePath = imageFrame.absoluteFilePath;
        }
        if ((i2 & 2) != 0) {
            mimeType = imageFrame.mimeType;
        }
        imageFrame.getClass();
        Intrinsics.checkNotNullParameter(absoluteFilePath, "absoluteFilePath");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        return new ImageFrame(absoluteFilePath, mimeType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageFrame)) {
            return false;
        }
        ImageFrame imageFrame = (ImageFrame) obj;
        return Intrinsics.areEqual(this.absoluteFilePath, imageFrame.absoluteFilePath) && Intrinsics.areEqual(this.mimeType, imageFrame.mimeType);
    }

    @Override // com.withpersona.sdk2.inquiry.governmentid.Frame
    public final String getMimeType() {
        return this.mimeType;
    }

    public final int hashCode() {
        return this.mimeType.hashCode() + (this.absoluteFilePath.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("ImageFrame(absoluteFilePath=", this.absoluteFilePath, ", mimeType=", this.mimeType, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.absoluteFilePath);
        dest.writeString(this.mimeType);
    }
}
