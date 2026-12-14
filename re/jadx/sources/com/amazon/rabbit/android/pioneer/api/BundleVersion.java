package com.amazon.rabbit.android.pioneer.api;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.OverscrollKt$$ExternalSyntheticLambda0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.geostudiogam.GeoStudioGamClient$$ExternalSyntheticLambda0;
import com.amazon.geostudiogam.GeoStudioGamClient$$ExternalSyntheticLambda1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BundleVersion.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0000H\u0096\u0082\u0004J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\r\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/pioneer/api/BundleVersion;", "", "major", "", "minor", "patch", "<init>", "(III)V", "getMajor", "()I", "getMinor", "getPatch", "compareTo", "other", "component1", "component2", "component3", "copy", "equals", "", "", "hashCode", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BundleVersion implements Comparable<BundleVersion> {
    public static final int $stable = 0;
    private final int major;
    private final int minor;
    private final int patch;

    public BundleVersion(int i2, int i3, int i4) {
        this.major = i2;
        this.minor = i3;
        this.patch = i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable compareTo$lambda$0(BundleVersion it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.major);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable compareTo$lambda$1(BundleVersion it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.minor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable compareTo$lambda$2(BundleVersion it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.patch);
    }

    public static /* synthetic */ BundleVersion copy$default(BundleVersion bundleVersion, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = bundleVersion.major;
        }
        if ((i5 & 2) != 0) {
            i3 = bundleVersion.minor;
        }
        if ((i5 & 4) != 0) {
            i4 = bundleVersion.patch;
        }
        return bundleVersion.copy(i2, i3, i4);
    }

    @Override // java.lang.Comparable
    public int compareTo(BundleVersion other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int i2 = 3;
        return ComparisonsKt__ComparisonsKt.compareValuesBy(this, other, (Function1<? super BundleVersion, ? extends Comparable<?>>[]) new Function1[]{new GeoStudioGamClient$$ExternalSyntheticLambda0(i2), new GeoStudioGamClient$$ExternalSyntheticLambda1(i2), new OverscrollKt$$ExternalSyntheticLambda0(4)});
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMajor() {
        return this.major;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMinor() {
        return this.minor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPatch() {
        return this.patch;
    }

    public final BundleVersion copy(int major, int minor, int patch) {
        return new BundleVersion(major, minor, patch);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BundleVersion)) {
            return false;
        }
        BundleVersion bundleVersion = (BundleVersion) other;
        return this.major == bundleVersion.major && this.minor == bundleVersion.minor && this.patch == bundleVersion.patch;
    }

    public final int getMajor() {
        return this.major;
    }

    public final int getMinor() {
        return this.minor;
    }

    public final int getPatch() {
        return this.patch;
    }

    public int hashCode() {
        return Integer.hashCode(this.patch) + F$$ExternalSyntheticOutline0.m(this.minor, Integer.hashCode(this.major) * 31, 31);
    }

    public String toString() {
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.patch, Camera2CapturePipeline$$ExternalSyntheticOutline0.m("BundleVersion(major=", this.major, ", minor=", this.minor, ", patch="));
    }
}
