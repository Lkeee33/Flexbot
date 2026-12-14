package com.withpersona.sdk2.inquiry.types.collected_data;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorCode.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0012j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0018"}, d2 = {"Lcom/withpersona/sdk2/inquiry/types/collected_data/ErrorCode;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "NetworkError", "CameraPermissionError", "SdkConfigurationError", "CameraCompatibilityError", "IntegrationError", "SessionTokenError", "RateLimitExceeded", "UnexpectedError", "NoDiskSpaceError", "WebRtcIntegrationError", "InvalidOneTimeLinkCode", "ExceptionError", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "inquiry-types_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ErrorCode implements Parcelable {
    NetworkError,
    CameraPermissionError,
    SdkConfigurationError,
    CameraCompatibilityError,
    IntegrationError,
    SessionTokenError,
    RateLimitExceeded,
    UnexpectedError,
    NoDiskSpaceError,
    WebRtcIntegrationError,
    InvalidOneTimeLinkCode,
    ExceptionError;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final Parcelable.Creator<ErrorCode> CREATOR = new Parcelable.Creator<ErrorCode>() { // from class: com.withpersona.sdk2.inquiry.types.collected_data.ErrorCode.Creator
        @Override // android.os.Parcelable.Creator
        public final ErrorCode createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return ErrorCode.valueOf(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final ErrorCode[] newArray(int i2) {
            return new ErrorCode[i2];
        }
    };

    public static EnumEntries<ErrorCode> getEntries() {
        return $ENTRIES;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(name());
    }
}
