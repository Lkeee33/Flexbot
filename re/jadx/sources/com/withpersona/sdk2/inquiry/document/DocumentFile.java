package com.withpersona.sdk2.inquiry.document;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DocumentFile.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/document/DocumentFile;", "Landroid/os/Parcelable;", "<init>", "()V", "Local", "Remote", "Lcom/withpersona/sdk2/inquiry/document/DocumentFile$Local;", "Lcom/withpersona/sdk2/inquiry/document/DocumentFile$Remote;", "document_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DocumentFile implements Parcelable {

    /* JADX INFO: compiled from: DocumentFile.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/document/DocumentFile$Local;", "Lcom/withpersona/sdk2/inquiry/document/DocumentFile;", "document_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Local extends DocumentFile {
        public static final Parcelable.Creator<Local> CREATOR = new Creator();
        public final String absoluteFilePath;
        public final CaptureMethod captureMethod;
        public final int uploadProgress;

        /* JADX INFO: compiled from: DocumentFile.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Local> {
            @Override // android.os.Parcelable.Creator
            public final Local createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Local(parcel.readString(), CaptureMethod.CREATOR.createFromParcel(parcel), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            public final Local[] newArray(int i2) {
                return new Local[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Local(String absoluteFilePath, CaptureMethod captureMethod, int i2) {
            super(0);
            Intrinsics.checkNotNullParameter(absoluteFilePath, "absoluteFilePath");
            Intrinsics.checkNotNullParameter(captureMethod, "captureMethod");
            this.absoluteFilePath = absoluteFilePath;
            this.captureMethod = captureMethod;
            this.uploadProgress = i2;
        }

        public static Local copy$default(Local local, String absoluteFilePath, CaptureMethod captureMethod, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                absoluteFilePath = local.absoluteFilePath;
            }
            if ((i3 & 2) != 0) {
                captureMethod = local.captureMethod;
            }
            if ((i3 & 4) != 0) {
                i2 = local.uploadProgress;
            }
            local.getClass();
            Intrinsics.checkNotNullParameter(absoluteFilePath, "absoluteFilePath");
            Intrinsics.checkNotNullParameter(captureMethod, "captureMethod");
            return new Local(absoluteFilePath, captureMethod, i2);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!Intrinsics.areEqual(Local.class, obj != null ? obj.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.document.DocumentFile.Local");
            return Intrinsics.areEqual(this.absoluteFilePath, ((Local) obj).absoluteFilePath);
        }

        public final int hashCode() {
            return this.absoluteFilePath.hashCode();
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Local(absoluteFilePath=");
            sb.append(this.absoluteFilePath);
            sb.append(", captureMethod=");
            sb.append(this.captureMethod);
            sb.append(", uploadProgress=");
            return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.uploadProgress, sb);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.absoluteFilePath);
            this.captureMethod.writeToParcel(dest, i2);
            dest.writeInt(this.uploadProgress);
        }
    }

    /* JADX INFO: compiled from: DocumentFile.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/document/DocumentFile$Remote;", "Lcom/withpersona/sdk2/inquiry/document/DocumentFile;", "document_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Remote extends DocumentFile {
        public static final Parcelable.Creator<Remote> CREATOR = new Creator();
        public final String absoluteFilePath;
        public final String documentFileId;
        public final String filename;
        public final String remoteUrl;

        /* JADX INFO: compiled from: DocumentFile.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Remote> {
            @Override // android.os.Parcelable.Creator
            public final Remote createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Remote(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final Remote[] newArray(int i2) {
                return new Remote[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Remote(String str, String str2, String remoteUrl, String documentFileId) {
            super(0);
            Intrinsics.checkNotNullParameter(remoteUrl, "remoteUrl");
            Intrinsics.checkNotNullParameter(documentFileId, "documentFileId");
            this.absoluteFilePath = str;
            this.filename = str2;
            this.remoteUrl = remoteUrl;
            this.documentFileId = documentFileId;
        }

        public static Remote copy$default(Remote remote, String str, String str2, String remoteUrl, String documentFileId, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = remote.absoluteFilePath;
            }
            if ((i2 & 2) != 0) {
                str2 = remote.filename;
            }
            if ((i2 & 4) != 0) {
                remoteUrl = remote.remoteUrl;
            }
            if ((i2 & 8) != 0) {
                documentFileId = remote.documentFileId;
            }
            remote.getClass();
            Intrinsics.checkNotNullParameter(remoteUrl, "remoteUrl");
            Intrinsics.checkNotNullParameter(documentFileId, "documentFileId");
            return new Remote(str, str2, remoteUrl, documentFileId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Remote)) {
                return false;
            }
            Remote remote = (Remote) obj;
            return Intrinsics.areEqual(this.absoluteFilePath, remote.absoluteFilePath) && Intrinsics.areEqual(this.filename, remote.filename) && Intrinsics.areEqual(this.remoteUrl, remote.remoteUrl) && Intrinsics.areEqual(this.documentFileId, remote.documentFileId);
        }

        public final int hashCode() {
            String str = this.absoluteFilePath;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.filename;
            return this.documentFileId.hashCode() + c$$ExternalSyntheticOutline0.m((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.remoteUrl);
        }

        public final String toString() {
            return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("Remote(absoluteFilePath=", this.absoluteFilePath, ", filename=", this.filename, ", remoteUrl="), this.remoteUrl, ", documentFileId=", this.documentFileId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.absoluteFilePath);
            dest.writeString(this.filename);
            dest.writeString(this.remoteUrl);
            dest.writeString(this.documentFileId);
        }
    }

    private DocumentFile() {
    }

    public /* synthetic */ DocumentFile(int i2) {
        this();
    }
}
