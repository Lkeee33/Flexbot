package com.withpersona.sdk2.inquiry.types.collected_data;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepData.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/types/collected_data/DocumentFile;", "Landroid/os/Parcelable;", "inquiry-types_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DocumentFile implements Parcelable {
    public static final Parcelable.Creator<DocumentFile> CREATOR = new Creator();
    public final File data;

    /* JADX INFO: compiled from: StepData.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DocumentFile> {
        @Override // android.os.Parcelable.Creator
        public final DocumentFile createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DocumentFile((File) parcel.readSerializable());
        }

        @Override // android.os.Parcelable.Creator
        public final DocumentFile[] newArray(int i2) {
            return new DocumentFile[i2];
        }
    }

    public DocumentFile(File data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }

    public static DocumentFile copy$default(DocumentFile documentFile, File data, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            data = documentFile.data;
        }
        documentFile.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        return new DocumentFile(data);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DocumentFile) && Intrinsics.areEqual(this.data, ((DocumentFile) obj).data);
    }

    public final int hashCode() {
        return this.data.hashCode();
    }

    public final String toString() {
        return "DocumentFile(data=" + this.data + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.data);
    }
}
