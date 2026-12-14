package com.withpersona.sdk2.inquiry.ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UiComponentErrorInfo.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/UiComponentErrorInfo;", "Landroid/os/Parcelable;", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UiComponentErrorInfo implements Parcelable {
    public static final Parcelable.Creator<UiComponentErrorInfo> CREATOR = new Creator();
    public final UiComponentError error;
    public final long timestamp;

    /* JADX INFO: compiled from: UiComponentErrorInfo.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<UiComponentErrorInfo> {
        @Override // android.os.Parcelable.Creator
        public final UiComponentErrorInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UiComponentErrorInfo((UiComponentError) parcel.readParcelable(UiComponentErrorInfo.class.getClassLoader()), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        public final UiComponentErrorInfo[] newArray(int i2) {
            return new UiComponentErrorInfo[i2];
        }
    }

    public /* synthetic */ UiComponentErrorInfo(UiComponentError uiComponentError) {
        this(uiComponentError, System.currentTimeMillis());
    }

    public UiComponentErrorInfo(UiComponentError error, long j2) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.error = error;
        this.timestamp = j2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final UiComponentError getError(long j2) {
        if (j2 > this.timestamp) {
            return null;
        }
        return this.error;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.error, i2);
        dest.writeLong(this.timestamp);
    }
}
