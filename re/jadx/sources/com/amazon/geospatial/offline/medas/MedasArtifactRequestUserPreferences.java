package com.amazon.geospatial.offline.medas;

import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasArtifactRequest.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/amazon/geospatial/offline/medas/MedasArtifactRequestUserPreferences;", "", "currentNetworkMode", "", "preferredNetworkMode", "noEvicts", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getCurrentNetworkMode", "()Ljava/lang/String;", "getPreferredNetworkMode", "getNoEvicts", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MedasArtifactRequestUserPreferences {
    private final String currentNetworkMode;
    private final boolean noEvicts;
    private final String preferredNetworkMode;

    public MedasArtifactRequestUserPreferences(String currentNetworkMode, String preferredNetworkMode, boolean z2) {
        Intrinsics.checkNotNullParameter(currentNetworkMode, "currentNetworkMode");
        Intrinsics.checkNotNullParameter(preferredNetworkMode, "preferredNetworkMode");
        this.currentNetworkMode = currentNetworkMode;
        this.preferredNetworkMode = preferredNetworkMode;
        this.noEvicts = z2;
    }

    public static /* synthetic */ MedasArtifactRequestUserPreferences copy$default(MedasArtifactRequestUserPreferences medasArtifactRequestUserPreferences, String str, String str2, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = medasArtifactRequestUserPreferences.currentNetworkMode;
        }
        if ((i2 & 2) != 0) {
            str2 = medasArtifactRequestUserPreferences.preferredNetworkMode;
        }
        if ((i2 & 4) != 0) {
            z2 = medasArtifactRequestUserPreferences.noEvicts;
        }
        return medasArtifactRequestUserPreferences.copy(str, str2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCurrentNetworkMode() {
        return this.currentNetworkMode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPreferredNetworkMode() {
        return this.preferredNetworkMode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getNoEvicts() {
        return this.noEvicts;
    }

    public final MedasArtifactRequestUserPreferences copy(String currentNetworkMode, String preferredNetworkMode, boolean noEvicts) {
        Intrinsics.checkNotNullParameter(currentNetworkMode, "currentNetworkMode");
        Intrinsics.checkNotNullParameter(preferredNetworkMode, "preferredNetworkMode");
        return new MedasArtifactRequestUserPreferences(currentNetworkMode, preferredNetworkMode, noEvicts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MedasArtifactRequestUserPreferences)) {
            return false;
        }
        MedasArtifactRequestUserPreferences medasArtifactRequestUserPreferences = (MedasArtifactRequestUserPreferences) other;
        return Intrinsics.areEqual(this.currentNetworkMode, medasArtifactRequestUserPreferences.currentNetworkMode) && Intrinsics.areEqual(this.preferredNetworkMode, medasArtifactRequestUserPreferences.preferredNetworkMode) && this.noEvicts == medasArtifactRequestUserPreferences.noEvicts;
    }

    public final String getCurrentNetworkMode() {
        return this.currentNetworkMode;
    }

    public final boolean getNoEvicts() {
        return this.noEvicts;
    }

    public final String getPreferredNetworkMode() {
        return this.preferredNetworkMode;
    }

    public int hashCode() {
        return Boolean.hashCode(this.noEvicts) + c$$ExternalSyntheticOutline0.m(this.currentNetworkMode.hashCode() * 31, 31, this.preferredNetworkMode);
    }

    public String toString() {
        String str = this.currentNetworkMode;
        String str2 = this.preferredNetworkMode;
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("MedasArtifactRequestUserPreferences(currentNetworkMode=", str, ", preferredNetworkMode=", str2, ", noEvicts="), this.noEvicts, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
