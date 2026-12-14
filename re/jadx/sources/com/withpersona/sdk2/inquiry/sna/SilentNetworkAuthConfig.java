package com.withpersona.sdk2.inquiry.sna;

import a.F$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SilentNetworkAuthConfig.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/sna/SilentNetworkAuthConfig;", "Landroid/os/Parcelable;", "sna_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SilentNetworkAuthConfig implements Parcelable {
    public static final Parcelable.Creator<SilentNetworkAuthConfig> CREATOR = new Creator();
    public final String checkUrl;
    public final int maxRedirects;
    public final long timeoutMs;

    /* JADX INFO: compiled from: SilentNetworkAuthConfig.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SilentNetworkAuthConfig> {
        @Override // android.os.Parcelable.Creator
        public final SilentNetworkAuthConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SilentNetworkAuthConfig(parcel.readString(), parcel.readInt(), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        public final SilentNetworkAuthConfig[] newArray(int i2) {
            return new SilentNetworkAuthConfig[i2];
        }
    }

    public SilentNetworkAuthConfig(String checkUrl, int i2, long j2) {
        Intrinsics.checkNotNullParameter(checkUrl, "checkUrl");
        this.checkUrl = checkUrl;
        this.maxRedirects = i2;
        this.timeoutMs = j2;
    }

    public static SilentNetworkAuthConfig copy$default(SilentNetworkAuthConfig silentNetworkAuthConfig, String checkUrl, int i2, long j2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            checkUrl = silentNetworkAuthConfig.checkUrl;
        }
        if ((i3 & 2) != 0) {
            i2 = silentNetworkAuthConfig.maxRedirects;
        }
        if ((i3 & 4) != 0) {
            j2 = silentNetworkAuthConfig.timeoutMs;
        }
        silentNetworkAuthConfig.getClass();
        Intrinsics.checkNotNullParameter(checkUrl, "checkUrl");
        return new SilentNetworkAuthConfig(checkUrl, i2, j2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SilentNetworkAuthConfig)) {
            return false;
        }
        SilentNetworkAuthConfig silentNetworkAuthConfig = (SilentNetworkAuthConfig) obj;
        return Intrinsics.areEqual(this.checkUrl, silentNetworkAuthConfig.checkUrl) && this.maxRedirects == silentNetworkAuthConfig.maxRedirects && this.timeoutMs == silentNetworkAuthConfig.timeoutMs;
    }

    public final int hashCode() {
        return Long.hashCode(this.timeoutMs) + F$$ExternalSyntheticOutline0.m(this.maxRedirects, this.checkUrl.hashCode() * 31, 31);
    }

    public final String toString() {
        return PendingValue$$ExternalSyntheticOutline0.m(this.timeoutMs, CrashDetailKeys.CLOSED_PARENTHESIS, AudioConfigUtil$$ExternalSyntheticOutline1.m(this.maxRedirects, "SilentNetworkAuthConfig(checkUrl=", this.checkUrl, ", maxRedirects=", ", timeoutMs="));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.checkUrl);
        dest.writeInt(this.maxRedirects);
        dest.writeLong(this.timeoutMs);
    }
}
