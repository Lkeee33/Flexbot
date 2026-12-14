package com.microblink.core.network;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/microblink/core/network/RequestTimeout;", "Landroid/os/Parcelable;", "Companion", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RequestTimeout implements Parcelable {
    private static final int DEFAULT_TIMEOUT = 10000;
    public final int connectionTimeoutMillis;
    public final int readTimeoutMillis;
    public final int writeTimeoutMillis;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public static final Parcelable.Creator<RequestTimeout> CREATOR = new Creator();
    private static final RequestTimeout DEFAULT = new RequestTimeout(10000, 10000, 10000);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/microblink/core/network/RequestTimeout$Companion;", "", "<init>", "()V", "", "DEFAULT_TIMEOUT", "I", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RequestTimeout> {
        @Override // android.os.Parcelable.Creator
        public final RequestTimeout createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RequestTimeout(parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final RequestTimeout[] newArray(int i2) {
            return new RequestTimeout[i2];
        }
    }

    public RequestTimeout(int i2, int i3, int i4) {
        this.connectionTimeoutMillis = i2;
        this.writeTimeoutMillis = i3;
        this.readTimeoutMillis = i4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i2) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeInt(this.connectionTimeoutMillis);
        out.writeInt(this.writeTimeoutMillis);
        out.writeInt(this.readTimeoutMillis);
    }
}
