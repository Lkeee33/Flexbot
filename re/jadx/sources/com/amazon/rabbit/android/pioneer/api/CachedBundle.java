package com.amazon.rabbit.android.pioneer.api;

import a.F$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.io.File;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CachedBundle.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/pioneer/api/CachedBundle;", "", "file", "Ljava/io/File;", "version", "Lcom/amazon/rabbit/android/pioneer/api/BundleVersion;", "contractVersion", "", "cachedAt", "Ljava/time/Instant;", "<init>", "(Ljava/io/File;Lcom/amazon/rabbit/android/pioneer/api/BundleVersion;ILjava/time/Instant;)V", "getFile", "()Ljava/io/File;", "getVersion", "()Lcom/amazon/rabbit/android/pioneer/api/BundleVersion;", "getContractVersion", "()I", "getCachedAt", "()Ljava/time/Instant;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CachedBundle {
    public static final int $stable = 8;
    private final Instant cachedAt;
    private final int contractVersion;
    private final File file;
    private final BundleVersion version;

    public CachedBundle(File file, BundleVersion version, int i2, Instant cachedAt) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(cachedAt, "cachedAt");
        this.file = file;
        this.version = version;
        this.contractVersion = i2;
        this.cachedAt = cachedAt;
    }

    public static /* synthetic */ CachedBundle copy$default(CachedBundle cachedBundle, File file, BundleVersion bundleVersion, int i2, Instant instant, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            file = cachedBundle.file;
        }
        if ((i3 & 2) != 0) {
            bundleVersion = cachedBundle.version;
        }
        if ((i3 & 4) != 0) {
            i2 = cachedBundle.contractVersion;
        }
        if ((i3 & 8) != 0) {
            instant = cachedBundle.cachedAt;
        }
        return cachedBundle.copy(file, bundleVersion, i2, instant);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final File getFile() {
        return this.file;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BundleVersion getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getContractVersion() {
        return this.contractVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Instant getCachedAt() {
        return this.cachedAt;
    }

    public final CachedBundle copy(File file, BundleVersion version, int contractVersion, Instant cachedAt) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(cachedAt, "cachedAt");
        return new CachedBundle(file, version, contractVersion, cachedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CachedBundle)) {
            return false;
        }
        CachedBundle cachedBundle = (CachedBundle) other;
        return Intrinsics.areEqual(this.file, cachedBundle.file) && Intrinsics.areEqual(this.version, cachedBundle.version) && this.contractVersion == cachedBundle.contractVersion && Intrinsics.areEqual(this.cachedAt, cachedBundle.cachedAt);
    }

    public final Instant getCachedAt() {
        return this.cachedAt;
    }

    public final int getContractVersion() {
        return this.contractVersion;
    }

    public final File getFile() {
        return this.file;
    }

    public final BundleVersion getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.cachedAt.hashCode() + F$$ExternalSyntheticOutline0.m(this.contractVersion, (this.version.hashCode() + (this.file.hashCode() * 31)) * 31, 31);
    }

    public String toString() {
        return "CachedBundle(file=" + this.file + ", version=" + this.version + ", contractVersion=" + this.contractVersion + ", cachedAt=" + this.cachedAt + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
