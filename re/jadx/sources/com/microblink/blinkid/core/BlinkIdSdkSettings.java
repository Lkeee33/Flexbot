package com.microblink.blinkid.core;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import com.microblink.core.network.RequestTimeout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/microblink/blinkid/core/BlinkIdSdkSettings;", "Landroid/os/Parcelable;", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class BlinkIdSdkSettings implements Parcelable {
    public static final Parcelable.Creator<BlinkIdSdkSettings> CREATOR = new Creator();
    public final boolean downloadResources;
    public final String licenseKey;
    public final String licensee;
    public final String microblinkProxyUrl;
    public final String resourceDownloadUrl;
    public final String resourceLocalFolder;
    public final RequestTimeout resourceRequestTimeout;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BlinkIdSdkSettings> {
        @Override // android.os.Parcelable.Creator
        public final BlinkIdSdkSettings createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BlinkIdSdkSettings(parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readString(), RequestTimeout.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final BlinkIdSdkSettings[] newArray(int i2) {
            return new BlinkIdSdkSettings[i2];
        }
    }

    public BlinkIdSdkSettings(String licenseKey, String str, boolean z2, String resourceDownloadUrl, String resourceLocalFolder, RequestTimeout resourceRequestTimeout, String str2) {
        Intrinsics.checkNotNullParameter(licenseKey, "licenseKey");
        Intrinsics.checkNotNullParameter(resourceDownloadUrl, "resourceDownloadUrl");
        Intrinsics.checkNotNullParameter(resourceLocalFolder, "resourceLocalFolder");
        Intrinsics.checkNotNullParameter(resourceRequestTimeout, "resourceRequestTimeout");
        this.licenseKey = licenseKey;
        this.licensee = str;
        this.downloadResources = z2;
        this.resourceDownloadUrl = resourceDownloadUrl;
        this.resourceLocalFolder = resourceLocalFolder;
        this.resourceRequestTimeout = resourceRequestTimeout;
        this.microblinkProxyUrl = str2;
    }

    public static BlinkIdSdkSettings copy$default(BlinkIdSdkSettings blinkIdSdkSettings, String licenseKey, String str, boolean z2, String resourceDownloadUrl, String resourceLocalFolder, RequestTimeout resourceRequestTimeout, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            licenseKey = blinkIdSdkSettings.licenseKey;
        }
        if ((i2 & 2) != 0) {
            str = blinkIdSdkSettings.licensee;
        }
        if ((i2 & 4) != 0) {
            z2 = blinkIdSdkSettings.downloadResources;
        }
        if ((i2 & 8) != 0) {
            resourceDownloadUrl = blinkIdSdkSettings.resourceDownloadUrl;
        }
        if ((i2 & 16) != 0) {
            resourceLocalFolder = blinkIdSdkSettings.resourceLocalFolder;
        }
        if ((i2 & 32) != 0) {
            resourceRequestTimeout = blinkIdSdkSettings.resourceRequestTimeout;
        }
        if ((i2 & 64) != 0) {
            str2 = blinkIdSdkSettings.microblinkProxyUrl;
        }
        String str3 = str2;
        blinkIdSdkSettings.getClass();
        Intrinsics.checkNotNullParameter(licenseKey, "licenseKey");
        Intrinsics.checkNotNullParameter(resourceDownloadUrl, "resourceDownloadUrl");
        Intrinsics.checkNotNullParameter(resourceLocalFolder, "resourceLocalFolder");
        Intrinsics.checkNotNullParameter(resourceRequestTimeout, "resourceRequestTimeout");
        RequestTimeout requestTimeout = resourceRequestTimeout;
        String str4 = resourceLocalFolder;
        boolean z3 = z2;
        return new BlinkIdSdkSettings(licenseKey, str, z3, resourceDownloadUrl, str4, requestTimeout, str3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BlinkIdSdkSettings)) {
            return false;
        }
        BlinkIdSdkSettings blinkIdSdkSettings = (BlinkIdSdkSettings) obj;
        return Intrinsics.areEqual(this.licenseKey, blinkIdSdkSettings.licenseKey) && Intrinsics.areEqual(this.licensee, blinkIdSdkSettings.licensee) && this.downloadResources == blinkIdSdkSettings.downloadResources && Intrinsics.areEqual(this.resourceDownloadUrl, blinkIdSdkSettings.resourceDownloadUrl) && Intrinsics.areEqual(this.resourceLocalFolder, blinkIdSdkSettings.resourceLocalFolder) && Intrinsics.areEqual(this.resourceRequestTimeout, blinkIdSdkSettings.resourceRequestTimeout) && Intrinsics.areEqual(this.microblinkProxyUrl, blinkIdSdkSettings.microblinkProxyUrl);
    }

    public final int hashCode() {
        int iHashCode = this.licenseKey.hashCode() * 31;
        String str = this.licensee;
        int iHashCode2 = (this.resourceRequestTimeout.hashCode() + a.a(this.resourceLocalFolder, a.a(this.resourceDownloadUrl, b.a(this.downloadResources, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31)) * 31;
        String str2 = this.microblinkProxyUrl;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlinkIdSdkSettings(licenseKey=");
        sb.append(this.licenseKey);
        sb.append(", licensee=");
        sb.append(this.licensee);
        sb.append(", downloadResources=");
        sb.append(this.downloadResources);
        sb.append(", resourceDownloadUrl=");
        sb.append(this.resourceDownloadUrl);
        sb.append(", resourceLocalFolder=");
        sb.append(this.resourceLocalFolder);
        sb.append(", resourceRequestTimeout=");
        sb.append(this.resourceRequestTimeout);
        sb.append(", microblinkProxyUrl=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.microblinkProxyUrl, sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i2) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.licenseKey);
        out.writeString(this.licensee);
        out.writeInt(this.downloadResources ? 1 : 0);
        out.writeString(this.resourceDownloadUrl);
        out.writeString(this.resourceLocalFolder);
        this.resourceRequestTimeout.writeToParcel(out, i2);
        out.writeString(this.microblinkProxyUrl);
    }
}
