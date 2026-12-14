package com.amazon.geospatial.offline;

import a.c$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.amazon.geospatial.offline.shared.RegionAssetType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfflineRegion.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\""}, d2 = {"Lcom/amazon/geospatial/offline/DownloadFiles;", "Landroid/os/Parcelable;", "fileUrl", "", MadsConstants.DOWNLOAD_TYPE, "assetType", "Lcom/amazon/geospatial/offline/shared/RegionAssetType;", "checksum", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/geospatial/offline/shared/RegionAssetType;Ljava/lang/String;)V", "getFileUrl", "()Ljava/lang/String;", "getDownloadType", "getAssetType", "()Lcom/amazon/geospatial/offline/shared/RegionAssetType;", "getChecksum", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DownloadFiles implements Parcelable {
    public static final Parcelable.Creator<DownloadFiles> CREATOR = new Creator();
    private final RegionAssetType assetType;
    private final String checksum;
    private final String downloadType;
    private final String fileUrl;

    /* JADX INFO: compiled from: OfflineRegion.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DownloadFiles> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DownloadFiles createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DownloadFiles(parcel.readString(), parcel.readString(), RegionAssetType.valueOf(parcel.readString()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DownloadFiles[] newArray(int i2) {
            return new DownloadFiles[i2];
        }
    }

    public DownloadFiles(String fileUrl, String downloadType, RegionAssetType assetType, String str) {
        Intrinsics.checkNotNullParameter(fileUrl, "fileUrl");
        Intrinsics.checkNotNullParameter(downloadType, "downloadType");
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        this.fileUrl = fileUrl;
        this.downloadType = downloadType;
        this.assetType = assetType;
        this.checksum = str;
    }

    public static /* synthetic */ DownloadFiles copy$default(DownloadFiles downloadFiles, String str, String str2, RegionAssetType regionAssetType, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = downloadFiles.fileUrl;
        }
        if ((i2 & 2) != 0) {
            str2 = downloadFiles.downloadType;
        }
        if ((i2 & 4) != 0) {
            regionAssetType = downloadFiles.assetType;
        }
        if ((i2 & 8) != 0) {
            str3 = downloadFiles.checksum;
        }
        return downloadFiles.copy(str, str2, regionAssetType, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFileUrl() {
        return this.fileUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDownloadType() {
        return this.downloadType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RegionAssetType getAssetType() {
        return this.assetType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getChecksum() {
        return this.checksum;
    }

    public final DownloadFiles copy(String fileUrl, String downloadType, RegionAssetType assetType, String checksum) {
        Intrinsics.checkNotNullParameter(fileUrl, "fileUrl");
        Intrinsics.checkNotNullParameter(downloadType, "downloadType");
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        return new DownloadFiles(fileUrl, downloadType, assetType, checksum);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadFiles)) {
            return false;
        }
        DownloadFiles downloadFiles = (DownloadFiles) other;
        return Intrinsics.areEqual(this.fileUrl, downloadFiles.fileUrl) && Intrinsics.areEqual(this.downloadType, downloadFiles.downloadType) && this.assetType == downloadFiles.assetType && Intrinsics.areEqual(this.checksum, downloadFiles.checksum);
    }

    public final RegionAssetType getAssetType() {
        return this.assetType;
    }

    public final String getChecksum() {
        return this.checksum;
    }

    public final String getDownloadType() {
        return this.downloadType;
    }

    public final String getFileUrl() {
        return this.fileUrl;
    }

    public int hashCode() {
        int iHashCode = (this.assetType.hashCode() + c$$ExternalSyntheticOutline0.m(this.fileUrl.hashCode() * 31, 31, this.downloadType)) * 31;
        String str = this.checksum;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.fileUrl;
        String str2 = this.downloadType;
        RegionAssetType regionAssetType = this.assetType;
        String str3 = this.checksum;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("DownloadFiles(fileUrl=", str, ", downloadType=", str2, ", assetType=");
        sbM.append(regionAssetType);
        sbM.append(", checksum=");
        sbM.append(str3);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.fileUrl);
        dest.writeString(this.downloadType);
        dest.writeString(this.assetType.name());
        dest.writeString(this.checksum);
    }
}
