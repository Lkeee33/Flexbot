package com.withpersona.sdk2.inquiry.steps.ui.components;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InputFileUploadComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/SelectedFile;", "Landroid/os/Parcelable;", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SelectedFile implements Parcelable {
    public static final Parcelable.Creator<SelectedFile> CREATOR = new Creator();
    public final String fileName;
    public final Uri uri;

    /* JADX INFO: compiled from: InputFileUploadComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SelectedFile> {
        @Override // android.os.Parcelable.Creator
        public final SelectedFile createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SelectedFile((Uri) parcel.readParcelable(SelectedFile.class.getClassLoader()), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final SelectedFile[] newArray(int i2) {
            return new SelectedFile[i2];
        }
    }

    public SelectedFile(Uri uri, String fileName) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.uri = uri;
        this.fileName = fileName;
    }

    public static SelectedFile copy$default(SelectedFile selectedFile, Uri uri, String fileName, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            uri = selectedFile.uri;
        }
        if ((i2 & 2) != 0) {
            fileName = selectedFile.fileName;
        }
        selectedFile.getClass();
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new SelectedFile(uri, fileName);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectedFile)) {
            return false;
        }
        SelectedFile selectedFile = (SelectedFile) obj;
        return Intrinsics.areEqual(this.uri, selectedFile.uri) && Intrinsics.areEqual(this.fileName, selectedFile.fileName);
    }

    public final int hashCode() {
        return this.fileName.hashCode() + (this.uri.hashCode() * 31);
    }

    public final String toString() {
        return "SelectedFile(uri=" + this.uri + ", fileName=" + this.fileName + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.uri, i2);
        dest.writeString(this.fileName);
    }
}
