package com.amazon.geospatial.offline.medas;

import androidx.annotation.Keep;
import com.amazon.geospatial.offline.OfflineRegion;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasArtifactResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/geospatial/offline/medas/RegionAction;", "", "offlineRegion", "Lcom/amazon/geospatial/offline/OfflineRegion;", "medasArtifactAction", "Lcom/amazon/geospatial/offline/medas/MedasArtifactAction;", "<init>", "(Lcom/amazon/geospatial/offline/OfflineRegion;Lcom/amazon/geospatial/offline/medas/MedasArtifactAction;)V", "getOfflineRegion", "()Lcom/amazon/geospatial/offline/OfflineRegion;", "getMedasArtifactAction", "()Lcom/amazon/geospatial/offline/medas/MedasArtifactAction;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RegionAction {
    private final MedasArtifactAction medasArtifactAction;
    private final OfflineRegion offlineRegion;

    public RegionAction(OfflineRegion offlineRegion, MedasArtifactAction medasArtifactAction) {
        Intrinsics.checkNotNullParameter(medasArtifactAction, "medasArtifactAction");
        this.offlineRegion = offlineRegion;
        this.medasArtifactAction = medasArtifactAction;
    }

    public static /* synthetic */ RegionAction copy$default(RegionAction regionAction, OfflineRegion offlineRegion, MedasArtifactAction medasArtifactAction, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            offlineRegion = regionAction.offlineRegion;
        }
        if ((i2 & 2) != 0) {
            medasArtifactAction = regionAction.medasArtifactAction;
        }
        return regionAction.copy(offlineRegion, medasArtifactAction);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OfflineRegion getOfflineRegion() {
        return this.offlineRegion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MedasArtifactAction getMedasArtifactAction() {
        return this.medasArtifactAction;
    }

    public final RegionAction copy(OfflineRegion offlineRegion, MedasArtifactAction medasArtifactAction) {
        Intrinsics.checkNotNullParameter(medasArtifactAction, "medasArtifactAction");
        return new RegionAction(offlineRegion, medasArtifactAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegionAction)) {
            return false;
        }
        RegionAction regionAction = (RegionAction) other;
        return Intrinsics.areEqual(this.offlineRegion, regionAction.offlineRegion) && this.medasArtifactAction == regionAction.medasArtifactAction;
    }

    public final MedasArtifactAction getMedasArtifactAction() {
        return this.medasArtifactAction;
    }

    public final OfflineRegion getOfflineRegion() {
        return this.offlineRegion;
    }

    public int hashCode() {
        OfflineRegion offlineRegion = this.offlineRegion;
        return this.medasArtifactAction.hashCode() + ((offlineRegion == null ? 0 : offlineRegion.hashCode()) * 31);
    }

    public String toString() {
        return "RegionAction(offlineRegion=" + this.offlineRegion + ", medasArtifactAction=" + this.medasArtifactAction + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
