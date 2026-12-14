package com.withpersona.sdk2.inquiry.steps.ui.components;

import android.os.Parcel;
import android.os.Parcelable;
import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImagePreviewComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/ImagePreviewComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/UiComponent;", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ImagePreviewComponent implements UiComponent {
    public static final Parcelable.Creator<ImagePreviewComponent> CREATOR = new Creator();
    public final long lastValueUpdateTs;
    public final String name;

    /* JADX INFO: compiled from: ImagePreviewComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ImagePreviewComponent> {
        @Override // android.os.Parcelable.Creator
        public final ImagePreviewComponent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ImagePreviewComponent(parcel.readString(), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        public final ImagePreviewComponent[] newArray(int i2) {
            return new ImagePreviewComponent[i2];
        }
    }

    public ImagePreviewComponent(String name, long j2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.lastValueUpdateTs = j2;
    }

    public static ImagePreviewComponent copy$default(ImagePreviewComponent imagePreviewComponent, String name, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            name = imagePreviewComponent.name;
        }
        if ((i2 & 2) != 0) {
            j2 = imagePreviewComponent.lastValueUpdateTs;
        }
        imagePreviewComponent.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        return new ImagePreviewComponent(name, j2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImagePreviewComponent)) {
            return false;
        }
        ImagePreviewComponent imagePreviewComponent = (ImagePreviewComponent) obj;
        return Intrinsics.areEqual(this.name, imagePreviewComponent.name) && this.lastValueUpdateTs == imagePreviewComponent.lastValueUpdateTs;
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent
    public final long getLastValueUpdateTs() {
        return this.lastValueUpdateTs;
    }

    @Override // com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent
    public final String getName() {
        return this.name;
    }

    public final int hashCode() {
        return Long.hashCode(this.lastValueUpdateTs) + (this.name.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(this.lastValueUpdateTs, "ImagePreviewComponent(name=", this.name, ", lastValueUpdateTs=");
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.name);
        dest.writeLong(this.lastValueUpdateTs);
    }
}
