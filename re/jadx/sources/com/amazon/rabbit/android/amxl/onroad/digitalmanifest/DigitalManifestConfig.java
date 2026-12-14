package com.amazon.rabbit.android.amxl.onroad.digitalmanifest;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DigitalManifestStopHelper.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/digitalmanifest/DigitalManifestConfig;", "", "expanderHeader", "", "expanderVisibility", "", "dividerVisibility", "shouldUpdateRecyclerView", "", "<init>", "(Ljava/lang/String;IIZ)V", "getExpanderHeader", "()Ljava/lang/String;", "getExpanderVisibility", "()I", "getDividerVisibility", "getShouldUpdateRecyclerView", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DigitalManifestConfig {
    private final int dividerVisibility;
    private final String expanderHeader;
    private final int expanderVisibility;
    private final boolean shouldUpdateRecyclerView;

    public DigitalManifestConfig(String expanderHeader, int i2, int i3, boolean z2) {
        Intrinsics.checkNotNullParameter(expanderHeader, "expanderHeader");
        this.expanderHeader = expanderHeader;
        this.expanderVisibility = i2;
        this.dividerVisibility = i3;
        this.shouldUpdateRecyclerView = z2;
    }

    public static /* synthetic */ DigitalManifestConfig copy$default(DigitalManifestConfig digitalManifestConfig, String str, int i2, int i3, boolean z2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = digitalManifestConfig.expanderHeader;
        }
        if ((i4 & 2) != 0) {
            i2 = digitalManifestConfig.expanderVisibility;
        }
        if ((i4 & 4) != 0) {
            i3 = digitalManifestConfig.dividerVisibility;
        }
        if ((i4 & 8) != 0) {
            z2 = digitalManifestConfig.shouldUpdateRecyclerView;
        }
        return digitalManifestConfig.copy(str, i2, i3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExpanderHeader() {
        return this.expanderHeader;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getExpanderVisibility() {
        return this.expanderVisibility;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDividerVisibility() {
        return this.dividerVisibility;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShouldUpdateRecyclerView() {
        return this.shouldUpdateRecyclerView;
    }

    public final DigitalManifestConfig copy(String expanderHeader, int expanderVisibility, int dividerVisibility, boolean shouldUpdateRecyclerView) {
        Intrinsics.checkNotNullParameter(expanderHeader, "expanderHeader");
        return new DigitalManifestConfig(expanderHeader, expanderVisibility, dividerVisibility, shouldUpdateRecyclerView);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigitalManifestConfig)) {
            return false;
        }
        DigitalManifestConfig digitalManifestConfig = (DigitalManifestConfig) other;
        return Intrinsics.areEqual(this.expanderHeader, digitalManifestConfig.expanderHeader) && this.expanderVisibility == digitalManifestConfig.expanderVisibility && this.dividerVisibility == digitalManifestConfig.dividerVisibility && this.shouldUpdateRecyclerView == digitalManifestConfig.shouldUpdateRecyclerView;
    }

    public final int getDividerVisibility() {
        return this.dividerVisibility;
    }

    public final String getExpanderHeader() {
        return this.expanderHeader;
    }

    public final int getExpanderVisibility() {
        return this.expanderVisibility;
    }

    public final boolean getShouldUpdateRecyclerView() {
        return this.shouldUpdateRecyclerView;
    }

    public int hashCode() {
        return Boolean.hashCode(this.shouldUpdateRecyclerView) + F$$ExternalSyntheticOutline0.m(this.dividerVisibility, F$$ExternalSyntheticOutline0.m(this.expanderVisibility, this.expanderHeader.hashCode() * 31, 31), 31);
    }

    public String toString() {
        String str = this.expanderHeader;
        int i2 = this.expanderVisibility;
        int i3 = this.dividerVisibility;
        boolean z2 = this.shouldUpdateRecyclerView;
        StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "DigitalManifestConfig(expanderHeader=", str, ", expanderVisibility=", ", dividerVisibility=");
        sbM.append(i3);
        sbM.append(", shouldUpdateRecyclerView=");
        sbM.append(z2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
