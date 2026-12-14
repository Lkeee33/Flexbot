package com.withpersona.sdk2.inquiry.document;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DocumentDescription.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/document/DocumentDescription;", "Landroid/os/Parcelable;", "document_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DocumentDescription implements Parcelable {
    public static final Parcelable.Creator<DocumentDescription> CREATOR = new Creator();
    public final String description;
    public final String kind;
    public final String prompt;
    public final String title;

    /* JADX INFO: compiled from: DocumentDescription.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DocumentDescription> {
        @Override // android.os.Parcelable.Creator
        public final DocumentDescription createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DocumentDescription(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final DocumentDescription[] newArray(int i2) {
            return new DocumentDescription[i2];
        }
    }

    public DocumentDescription(String kind, String title, String prompt, String description) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(description, "description");
        this.kind = kind;
        this.title = title;
        this.prompt = prompt;
        this.description = description;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.kind);
        dest.writeString(this.title);
        dest.writeString(this.prompt);
        dest.writeString(this.description);
    }
}
