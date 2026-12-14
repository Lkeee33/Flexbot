package com.amazon.geospatial.offline.medas;

import a.B$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.L$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasArtifactRequest.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/amazon/geospatial/offline/medas/ArtifactRequestRegionInfo;", "", "id", "", "artifactInfo", "", "Lcom/amazon/geospatial/offline/medas/MedasRequestArtifactInfo;", "isUserSelection", "", "regionVersion", "<init>", "(Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getArtifactInfo", "()Ljava/util/List;", "()Z", "getRegionVersion", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ArtifactRequestRegionInfo {
    private final List<MedasRequestArtifactInfo> artifactInfo;
    private final String id;
    private final boolean isUserSelection;
    private final String regionVersion;

    public ArtifactRequestRegionInfo(String id, List<MedasRequestArtifactInfo> artifactInfo, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(artifactInfo, "artifactInfo");
        this.id = id;
        this.artifactInfo = artifactInfo;
        this.isUserSelection = z2;
        this.regionVersion = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ArtifactRequestRegionInfo copy$default(ArtifactRequestRegionInfo artifactRequestRegionInfo, String str, List list, boolean z2, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = artifactRequestRegionInfo.id;
        }
        if ((i2 & 2) != 0) {
            list = artifactRequestRegionInfo.artifactInfo;
        }
        if ((i2 & 4) != 0) {
            z2 = artifactRequestRegionInfo.isUserSelection;
        }
        if ((i2 & 8) != 0) {
            str2 = artifactRequestRegionInfo.regionVersion;
        }
        return artifactRequestRegionInfo.copy(str, list, z2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<MedasRequestArtifactInfo> component2() {
        return this.artifactInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsUserSelection() {
        return this.isUserSelection;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRegionVersion() {
        return this.regionVersion;
    }

    public final ArtifactRequestRegionInfo copy(String id, List<MedasRequestArtifactInfo> artifactInfo, boolean isUserSelection, String regionVersion) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(artifactInfo, "artifactInfo");
        return new ArtifactRequestRegionInfo(id, artifactInfo, isUserSelection, regionVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArtifactRequestRegionInfo)) {
            return false;
        }
        ArtifactRequestRegionInfo artifactRequestRegionInfo = (ArtifactRequestRegionInfo) other;
        return Intrinsics.areEqual(this.id, artifactRequestRegionInfo.id) && Intrinsics.areEqual(this.artifactInfo, artifactRequestRegionInfo.artifactInfo) && this.isUserSelection == artifactRequestRegionInfo.isUserSelection && Intrinsics.areEqual(this.regionVersion, artifactRequestRegionInfo.regionVersion);
    }

    public final List<MedasRequestArtifactInfo> getArtifactInfo() {
        return this.artifactInfo;
    }

    public final String getId() {
        return this.id;
    }

    public final String getRegionVersion() {
        return this.regionVersion;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.artifactInfo), 31, this.isUserSelection);
        String str = this.regionVersion;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public final boolean isUserSelection() {
        return this.isUserSelection;
    }

    public String toString() {
        String str = this.id;
        List<MedasRequestArtifactInfo> list = this.artifactInfo;
        return L$$ExternalSyntheticOutline0.m(", regionVersion=", this.regionVersion, CrashDetailKeys.CLOSED_PARENTHESIS, V$$ExternalSyntheticOutline0.m("ArtifactRequestRegionInfo(id=", str, ", artifactInfo=", ", isUserSelection=", list), this.isUserSelection);
    }
}
