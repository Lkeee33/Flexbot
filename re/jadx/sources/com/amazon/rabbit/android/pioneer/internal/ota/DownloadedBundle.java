package com.amazon.rabbit.android.pioneer.internal.ota;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.pioneer.api.BundleVersion;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BundleDownloader.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/pioneer/internal/ota/DownloadedBundle;", "", "stagedFile", "Ljava/io/File;", "version", "Lcom/amazon/rabbit/android/pioneer/api/BundleVersion;", "contractVersion", "", "<init>", "(Ljava/io/File;Lcom/amazon/rabbit/android/pioneer/api/BundleVersion;I)V", "getStagedFile", "()Ljava/io/File;", "getVersion", "()Lcom/amazon/rabbit/android/pioneer/api/BundleVersion;", "getContractVersion", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DownloadedBundle {
    public static final int $stable = 8;
    private final int contractVersion;
    private final File stagedFile;
    private final BundleVersion version;

    public DownloadedBundle(File stagedFile, BundleVersion version, int i2) {
        Intrinsics.checkNotNullParameter(stagedFile, "stagedFile");
        Intrinsics.checkNotNullParameter(version, "version");
        this.stagedFile = stagedFile;
        this.version = version;
        this.contractVersion = i2;
    }

    public static /* synthetic */ DownloadedBundle copy$default(DownloadedBundle downloadedBundle, File file, BundleVersion bundleVersion, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            file = downloadedBundle.stagedFile;
        }
        if ((i3 & 2) != 0) {
            bundleVersion = downloadedBundle.version;
        }
        if ((i3 & 4) != 0) {
            i2 = downloadedBundle.contractVersion;
        }
        return downloadedBundle.copy(file, bundleVersion, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final File getStagedFile() {
        return this.stagedFile;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BundleVersion getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getContractVersion() {
        return this.contractVersion;
    }

    public final DownloadedBundle copy(File stagedFile, BundleVersion version, int contractVersion) {
        Intrinsics.checkNotNullParameter(stagedFile, "stagedFile");
        Intrinsics.checkNotNullParameter(version, "version");
        return new DownloadedBundle(stagedFile, version, contractVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadedBundle)) {
            return false;
        }
        DownloadedBundle downloadedBundle = (DownloadedBundle) other;
        return Intrinsics.areEqual(this.stagedFile, downloadedBundle.stagedFile) && Intrinsics.areEqual(this.version, downloadedBundle.version) && this.contractVersion == downloadedBundle.contractVersion;
    }

    public final int getContractVersion() {
        return this.contractVersion;
    }

    public final File getStagedFile() {
        return this.stagedFile;
    }

    public final BundleVersion getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Integer.hashCode(this.contractVersion) + ((this.version.hashCode() + (this.stagedFile.hashCode() * 31)) * 31);
    }

    public String toString() {
        File file = this.stagedFile;
        BundleVersion bundleVersion = this.version;
        int i2 = this.contractVersion;
        StringBuilder sb = new StringBuilder("DownloadedBundle(stagedFile=");
        sb.append(file);
        sb.append(", version=");
        sb.append(bundleVersion);
        sb.append(", contractVersion=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, i2, sb);
    }
}
