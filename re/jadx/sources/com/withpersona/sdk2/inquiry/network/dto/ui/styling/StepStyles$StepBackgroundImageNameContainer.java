package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$StepBackgroundImageNameContainer", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StepStyles$StepBackgroundImageNameContainer implements Parcelable {
    public static final Parcelable.Creator<StepStyles$StepBackgroundImageNameContainer> CREATOR = new Creator();
    public final String localName;

    /* JADX INFO: compiled from: StepStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StepStyles$StepBackgroundImageNameContainer> {
        @Override // android.os.Parcelable.Creator
        public final StepStyles$StepBackgroundImageNameContainer createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StepStyles$StepBackgroundImageNameContainer(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final StepStyles$StepBackgroundImageNameContainer[] newArray(int i2) {
            return new StepStyles$StepBackgroundImageNameContainer[i2];
        }
    }

    public StepStyles$StepBackgroundImageNameContainer(String str) {
        this.localName = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.localName);
    }
}
