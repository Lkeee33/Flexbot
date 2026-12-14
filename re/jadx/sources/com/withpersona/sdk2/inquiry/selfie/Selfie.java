package com.withpersona.sdk2.inquiry.selfie;

import a.F$$ExternalSyntheticOutline1;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.parser.CLElement$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.securedelivery.getgarageopenmode.GetGarageOpenModeTaskKt;
import com.withpersona.sdk2.camera.selfie.Pose;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Selfie.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/withpersona/sdk2/inquiry/selfie/Selfie;", "Landroid/os/Parcelable;", "<init>", "()V", "CaptureMethod", "SelfieImage", "SelfieVideo", "Lcom/withpersona/sdk2/inquiry/selfie/Selfie$SelfieImage;", "Lcom/withpersona/sdk2/inquiry/selfie/Selfie$SelfieVideo;", "selfie_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class Selfie implements Parcelable {

    /* JADX INFO: compiled from: Selfie.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/withpersona/sdk2/inquiry/selfie/Selfie$CaptureMethod;", "", "method", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getMethod", "()Ljava/lang/String;", GetGarageOpenModeTaskKt.OPEN_MODE_AUTO, "MANUAL", "selfie_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum CaptureMethod {
        AUTO("auto"),
        MANUAL("manual");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String method;

        CaptureMethod(String str) {
            this.method = str;
        }

        public static EnumEntries<CaptureMethod> getEntries() {
            return $ENTRIES;
        }

        public final String getMethod() {
            return this.method;
        }
    }

    /* JADX INFO: compiled from: Selfie.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/selfie/Selfie$SelfieImage;", "Lcom/withpersona/sdk2/inquiry/selfie/Selfie;", "selfie_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SelfieImage extends Selfie {
        public static final Parcelable.Creator<SelfieImage> CREATOR = new Creator();
        public final CaptureMethod captureMethod;
        public final long capturedTimestamp;
        public final String filePath;
        public final Pose pose;
        public final String token;

        /* JADX INFO: compiled from: Selfie.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SelfieImage> {
            @Override // android.os.Parcelable.Creator
            public final SelfieImage createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new SelfieImage(CaptureMethod.valueOf(parcel.readString()), Pose.valueOf(parcel.readString()), parcel.readLong(), parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final SelfieImage[] newArray(int i2) {
                return new SelfieImage[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelfieImage(CaptureMethod captureMethod, Pose pose, long j2, String str, String filePath) {
            super(0);
            Intrinsics.checkNotNullParameter(captureMethod, "captureMethod");
            Intrinsics.checkNotNullParameter(pose, "pose");
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            this.captureMethod = captureMethod;
            this.pose = pose;
            this.capturedTimestamp = j2;
            this.token = str;
            this.filePath = filePath;
        }

        public static SelfieImage copy$default(SelfieImage selfieImage, CaptureMethod captureMethod, Pose pose, long j2, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                captureMethod = selfieImage.captureMethod;
            }
            if ((i2 & 2) != 0) {
                pose = selfieImage.pose;
            }
            if ((i2 & 4) != 0) {
                j2 = selfieImage.capturedTimestamp;
            }
            if ((i2 & 8) != 0) {
                str = selfieImage.token;
            }
            if ((i2 & 16) != 0) {
                str2 = selfieImage.filePath;
            }
            String filePath = str2;
            selfieImage.getClass();
            Intrinsics.checkNotNullParameter(captureMethod, "captureMethod");
            Intrinsics.checkNotNullParameter(pose, "pose");
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            String str3 = str;
            long j3 = j2;
            return new SelfieImage(captureMethod, pose, j3, str3, filePath);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SelfieImage)) {
                return false;
            }
            SelfieImage selfieImage = (SelfieImage) obj;
            return this.captureMethod == selfieImage.captureMethod && this.pose == selfieImage.pose && this.capturedTimestamp == selfieImage.capturedTimestamp && Intrinsics.areEqual(this.token, selfieImage.token) && Intrinsics.areEqual(this.filePath, selfieImage.filePath);
        }

        @Override // com.withpersona.sdk2.inquiry.selfie.Selfie
        public final CaptureMethod getCaptureMethod() {
            return this.captureMethod;
        }

        @Override // com.withpersona.sdk2.inquiry.selfie.Selfie
        public final List<String> getFilePaths() {
            return CollectionsKt__CollectionsJVMKt.listOf(this.filePath);
        }

        public final int hashCode() {
            int iM = F$$ExternalSyntheticOutline1.m((this.pose.hashCode() + (this.captureMethod.hashCode() * 31)) * 31, 31, this.capturedTimestamp);
            String str = this.token;
            return this.filePath.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SelfieImage(captureMethod=");
            sb.append(this.captureMethod);
            sb.append(", pose=");
            sb.append(this.pose);
            sb.append(", capturedTimestamp=");
            CLElement$$ExternalSyntheticOutline0.m(this.capturedTimestamp, ", token=", this.token, sb);
            return MetricSchema$$ExternalSyntheticOutline1.m(sb, ", filePath=", this.filePath, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.captureMethod.name());
            dest.writeString(this.pose.name());
            dest.writeLong(this.capturedTimestamp);
            dest.writeString(this.token);
            dest.writeString(this.filePath);
        }
    }

    /* JADX INFO: compiled from: Selfie.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/selfie/Selfie$SelfieVideo;", "Lcom/withpersona/sdk2/inquiry/selfie/Selfie;", "selfie_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SelfieVideo extends Selfie {
        public static final Parcelable.Creator<SelfieVideo> CREATOR = new Creator();
        public final CaptureMethod captureMethod;
        public final List<String> filePaths;
        public final long startTime;

        /* JADX INFO: compiled from: Selfie.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SelfieVideo> {
            @Override // android.os.Parcelable.Creator
            public final SelfieVideo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new SelfieVideo(parcel.createStringArrayList(), CaptureMethod.valueOf(parcel.readString()), parcel.readLong());
            }

            @Override // android.os.Parcelable.Creator
            public final SelfieVideo[] newArray(int i2) {
                return new SelfieVideo[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelfieVideo(List<String> filePaths, CaptureMethod captureMethod, long j2) {
            super(0);
            Intrinsics.checkNotNullParameter(filePaths, "filePaths");
            Intrinsics.checkNotNullParameter(captureMethod, "captureMethod");
            this.filePaths = filePaths;
            this.captureMethod = captureMethod;
            this.startTime = j2;
        }

        public static SelfieVideo copy$default(SelfieVideo selfieVideo, List filePaths, CaptureMethod captureMethod, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                filePaths = selfieVideo.filePaths;
            }
            if ((i2 & 2) != 0) {
                captureMethod = selfieVideo.captureMethod;
            }
            if ((i2 & 4) != 0) {
                j2 = selfieVideo.startTime;
            }
            selfieVideo.getClass();
            Intrinsics.checkNotNullParameter(filePaths, "filePaths");
            Intrinsics.checkNotNullParameter(captureMethod, "captureMethod");
            return new SelfieVideo(filePaths, captureMethod, j2);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SelfieVideo)) {
                return false;
            }
            SelfieVideo selfieVideo = (SelfieVideo) obj;
            return Intrinsics.areEqual(this.filePaths, selfieVideo.filePaths) && this.captureMethod == selfieVideo.captureMethod && this.startTime == selfieVideo.startTime;
        }

        @Override // com.withpersona.sdk2.inquiry.selfie.Selfie
        public final CaptureMethod getCaptureMethod() {
            return this.captureMethod;
        }

        @Override // com.withpersona.sdk2.inquiry.selfie.Selfie
        public final List<String> getFilePaths() {
            return this.filePaths;
        }

        public final int hashCode() {
            return Long.hashCode(this.startTime) + ((this.captureMethod.hashCode() + (this.filePaths.hashCode() * 31)) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SelfieVideo(filePaths=");
            sb.append(this.filePaths);
            sb.append(", captureMethod=");
            sb.append(this.captureMethod);
            sb.append(", startTime=");
            return PendingValue$$ExternalSyntheticOutline0.m(this.startTime, CrashDetailKeys.CLOSED_PARENTHESIS, sb);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeStringList(this.filePaths);
            dest.writeString(this.captureMethod.name());
            dest.writeLong(this.startTime);
        }
    }

    private Selfie() {
    }

    public /* synthetic */ Selfie(int i2) {
        this();
    }

    public abstract CaptureMethod getCaptureMethod();

    public abstract List<String> getFilePaths();
}
