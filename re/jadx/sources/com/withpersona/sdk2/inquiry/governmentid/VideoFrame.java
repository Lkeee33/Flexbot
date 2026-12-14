package com.withpersona.sdk2.inquiry.governmentid;

import a.c$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.amazon.accesscommontypes.DeviceSetting$Builder$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GovernmentId.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/VideoFrame;", "Lcom/withpersona/sdk2/inquiry/governmentid/Frame;", "government-id_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VideoFrame implements Frame {
    public static final Parcelable.Creator<VideoFrame> CREATOR = new Creator();
    public final List<String> absoluteFilePaths;
    public final String mimeType;
    public final long startTime;

    /* JADX INFO: compiled from: GovernmentId.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<VideoFrame> {
        @Override // android.os.Parcelable.Creator
        public final VideoFrame createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            return new VideoFrame(parcel.readLong(), parcel.readString(), arrayListCreateStringArrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final VideoFrame[] newArray(int i2) {
            return new VideoFrame[i2];
        }
    }

    public VideoFrame(long j2, String mimeType, List absoluteFilePaths) {
        Intrinsics.checkNotNullParameter(absoluteFilePaths, "absoluteFilePaths");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        this.absoluteFilePaths = absoluteFilePaths;
        this.mimeType = mimeType;
        this.startTime = j2;
    }

    public static VideoFrame copy$default(VideoFrame videoFrame, List absoluteFilePaths, String mimeType, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            absoluteFilePaths = videoFrame.absoluteFilePaths;
        }
        if ((i2 & 2) != 0) {
            mimeType = videoFrame.mimeType;
        }
        if ((i2 & 4) != 0) {
            j2 = videoFrame.startTime;
        }
        videoFrame.getClass();
        Intrinsics.checkNotNullParameter(absoluteFilePaths, "absoluteFilePaths");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        return new VideoFrame(j2, mimeType, absoluteFilePaths);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoFrame)) {
            return false;
        }
        VideoFrame videoFrame = (VideoFrame) obj;
        return Intrinsics.areEqual(this.absoluteFilePaths, videoFrame.absoluteFilePaths) && Intrinsics.areEqual(this.mimeType, videoFrame.mimeType) && this.startTime == videoFrame.startTime;
    }

    @Override // com.withpersona.sdk2.inquiry.governmentid.Frame
    public final String getMimeType() {
        return this.mimeType;
    }

    public final int hashCode() {
        return Long.hashCode(this.startTime) + c$$ExternalSyntheticOutline0.m(this.absoluteFilePaths.hashCode() * 31, 31, this.mimeType);
    }

    public final String toString() {
        return PendingValue$$ExternalSyntheticOutline0.m(this.startTime, CrashDetailKeys.CLOSED_PARENTHESIS, DeviceSetting$Builder$$ExternalSyntheticOutline0.m("VideoFrame(absoluteFilePaths=", ", mimeType=", this.mimeType, ", startTime=", this.absoluteFilePaths));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.absoluteFilePaths);
        dest.writeString(this.mimeType);
        dest.writeLong(this.startTime);
    }
}
