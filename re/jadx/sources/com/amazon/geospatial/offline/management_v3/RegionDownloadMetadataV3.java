package com.amazon.geospatial.offline.management_v3;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import com.amazon.geo.mapsv2.util.PlatformExtensionsKt;
import com.amazon.geospatial.offline.RegionMetadataV3;
import com.amazon.geospatial.offline.shared.RegionDownloadMetrics;
import com.amazon.geospatial.offline.shared.RegionDownloadState;
import com.amazon.geospatial.offline.shared.cellbased.RegionDownloadType;
import com.amazon.majixplatform.log.MLog;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RegionDownloadMetadataV3.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020\u001fJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\t\u0010&\u001a\u00020\fHÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003JO\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001J\u0014\u0010)\u001a\u00020\u001f2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010+\u001a\u00020,HÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\u001c\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013¨\u0006."}, d2 = {"Lcom/amazon/geospatial/offline/management_v3/RegionDownloadMetadataV3;", "", "regionMetadata", "Lcom/amazon/geospatial/offline/RegionMetadataV3;", "vizDownloadEtag", "", "navDownloadEtag", "regionDownloadType", "Lcom/amazon/geospatial/offline/shared/cellbased/RegionDownloadType;", "regionDownloadState", "Lcom/amazon/geospatial/offline/shared/RegionDownloadState;", "regionDownloadMetrics", "Lcom/amazon/geospatial/offline/shared/RegionDownloadMetrics;", "metadataVersion", "<init>", "(Lcom/amazon/geospatial/offline/RegionMetadataV3;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/geospatial/offline/shared/cellbased/RegionDownloadType;Lcom/amazon/geospatial/offline/shared/RegionDownloadState;Lcom/amazon/geospatial/offline/shared/RegionDownloadMetrics;Ljava/lang/String;)V", "getRegionMetadata", "()Lcom/amazon/geospatial/offline/RegionMetadataV3;", "getVizDownloadEtag", "()Ljava/lang/String;", "getNavDownloadEtag", "getRegionDownloadType", "()Lcom/amazon/geospatial/offline/shared/cellbased/RegionDownloadType;", "getRegionDownloadState", "()Lcom/amazon/geospatial/offline/shared/RegionDownloadState;", "getRegionDownloadMetrics", "()Lcom/amazon/geospatial/offline/shared/RegionDownloadMetrics;", "getMetadataVersion", "regionId", "getRegionId", "canResume", "", "shouldClean", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RegionDownloadMetadataV3 {

    @SerializedName("metadataVersion")
    private final String metadataVersion;

    @SerializedName("navDownloadEtag")
    private final String navDownloadEtag;

    @SerializedName("regionDownloadMetrics")
    private final RegionDownloadMetrics regionDownloadMetrics;

    @SerializedName("regionDownloadState")
    private final RegionDownloadState regionDownloadState;

    @SerializedName("regionDownloadType")
    private final RegionDownloadType regionDownloadType;
    private final String regionId;

    @SerializedName("regionMetadata")
    private final RegionMetadataV3 regionMetadata;

    @SerializedName("vizDownloadEtag")
    private final String vizDownloadEtag;

    /* JADX INFO: compiled from: RegionDownloadMetadataV3.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RegionDownloadState.values().length];
            try {
                iArr[RegionDownloadState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RegionDownloadState.FETCHING_MANIFEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RegionDownloadState.READY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RegionDownloadState.IN_PROGRESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RegionDownloadState.SUSPENDING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RegionDownloadState.SUSPENDED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RegionDownloadState.IMPORTING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[RegionDownloadState.IMPORTED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[RegionDownloadState.FINALIZING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[RegionDownloadState.STOPPED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[RegionDownloadState.FAILED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[RegionDownloadState.COMPLETE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RegionDownloadMetadataV3(RegionMetadataV3 regionMetadata, String vizDownloadEtag, String navDownloadEtag, RegionDownloadType regionDownloadType, RegionDownloadState regionDownloadState, RegionDownloadMetrics regionDownloadMetrics, String metadataVersion) {
        Intrinsics.checkNotNullParameter(regionMetadata, "regionMetadata");
        Intrinsics.checkNotNullParameter(vizDownloadEtag, "vizDownloadEtag");
        Intrinsics.checkNotNullParameter(navDownloadEtag, "navDownloadEtag");
        Intrinsics.checkNotNullParameter(regionDownloadType, "regionDownloadType");
        Intrinsics.checkNotNullParameter(regionDownloadState, "regionDownloadState");
        Intrinsics.checkNotNullParameter(regionDownloadMetrics, "regionDownloadMetrics");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        this.regionMetadata = regionMetadata;
        this.vizDownloadEtag = vizDownloadEtag;
        this.navDownloadEtag = navDownloadEtag;
        this.regionDownloadType = regionDownloadType;
        this.regionDownloadState = regionDownloadState;
        this.regionDownloadMetrics = regionDownloadMetrics;
        this.metadataVersion = metadataVersion;
        this.regionId = regionMetadata.getRegionId();
    }

    public /* synthetic */ RegionDownloadMetadataV3(RegionMetadataV3 regionMetadataV3, String str, String str2, RegionDownloadType regionDownloadType, RegionDownloadState regionDownloadState, RegionDownloadMetrics regionDownloadMetrics, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(regionMetadataV3, str, str2, regionDownloadType, regionDownloadState, regionDownloadMetrics, (i2 & 64) != 0 ? "3" : str3);
    }

    public static /* synthetic */ RegionDownloadMetadataV3 copy$default(RegionDownloadMetadataV3 regionDownloadMetadataV3, RegionMetadataV3 regionMetadataV3, String str, String str2, RegionDownloadType regionDownloadType, RegionDownloadState regionDownloadState, RegionDownloadMetrics regionDownloadMetrics, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            regionMetadataV3 = regionDownloadMetadataV3.regionMetadata;
        }
        if ((i2 & 2) != 0) {
            str = regionDownloadMetadataV3.vizDownloadEtag;
        }
        if ((i2 & 4) != 0) {
            str2 = regionDownloadMetadataV3.navDownloadEtag;
        }
        if ((i2 & 8) != 0) {
            regionDownloadType = regionDownloadMetadataV3.regionDownloadType;
        }
        if ((i2 & 16) != 0) {
            regionDownloadState = regionDownloadMetadataV3.regionDownloadState;
        }
        if ((i2 & 32) != 0) {
            regionDownloadMetrics = regionDownloadMetadataV3.regionDownloadMetrics;
        }
        if ((i2 & 64) != 0) {
            str3 = regionDownloadMetadataV3.metadataVersion;
        }
        RegionDownloadMetrics regionDownloadMetrics2 = regionDownloadMetrics;
        String str4 = str3;
        RegionDownloadState regionDownloadState2 = regionDownloadState;
        String str5 = str2;
        return regionDownloadMetadataV3.copy(regionMetadataV3, str, str5, regionDownloadType, regionDownloadState2, regionDownloadMetrics2, str4);
    }

    public final boolean canResume() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.regionDownloadState.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return true;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                return false;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RegionMetadataV3 getRegionMetadata() {
        return this.regionMetadata;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVizDownloadEtag() {
        return this.vizDownloadEtag;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNavDownloadEtag() {
        return this.navDownloadEtag;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RegionDownloadType getRegionDownloadType() {
        return this.regionDownloadType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RegionDownloadState getRegionDownloadState() {
        return this.regionDownloadState;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final RegionDownloadMetrics getRegionDownloadMetrics() {
        return this.regionDownloadMetrics;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMetadataVersion() {
        return this.metadataVersion;
    }

    public final RegionDownloadMetadataV3 copy(RegionMetadataV3 regionMetadata, String vizDownloadEtag, String navDownloadEtag, RegionDownloadType regionDownloadType, RegionDownloadState regionDownloadState, RegionDownloadMetrics regionDownloadMetrics, String metadataVersion) {
        Intrinsics.checkNotNullParameter(regionMetadata, "regionMetadata");
        Intrinsics.checkNotNullParameter(vizDownloadEtag, "vizDownloadEtag");
        Intrinsics.checkNotNullParameter(navDownloadEtag, "navDownloadEtag");
        Intrinsics.checkNotNullParameter(regionDownloadType, "regionDownloadType");
        Intrinsics.checkNotNullParameter(regionDownloadState, "regionDownloadState");
        Intrinsics.checkNotNullParameter(regionDownloadMetrics, "regionDownloadMetrics");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        return new RegionDownloadMetadataV3(regionMetadata, vizDownloadEtag, navDownloadEtag, regionDownloadType, regionDownloadState, regionDownloadMetrics, metadataVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegionDownloadMetadataV3)) {
            return false;
        }
        RegionDownloadMetadataV3 regionDownloadMetadataV3 = (RegionDownloadMetadataV3) other;
        return Intrinsics.areEqual(this.regionMetadata, regionDownloadMetadataV3.regionMetadata) && Intrinsics.areEqual(this.vizDownloadEtag, regionDownloadMetadataV3.vizDownloadEtag) && Intrinsics.areEqual(this.navDownloadEtag, regionDownloadMetadataV3.navDownloadEtag) && this.regionDownloadType == regionDownloadMetadataV3.regionDownloadType && this.regionDownloadState == regionDownloadMetadataV3.regionDownloadState && Intrinsics.areEqual(this.regionDownloadMetrics, regionDownloadMetadataV3.regionDownloadMetrics) && Intrinsics.areEqual(this.metadataVersion, regionDownloadMetadataV3.metadataVersion);
    }

    public final String getMetadataVersion() {
        return this.metadataVersion;
    }

    public final String getNavDownloadEtag() {
        return this.navDownloadEtag;
    }

    public final RegionDownloadMetrics getRegionDownloadMetrics() {
        return this.regionDownloadMetrics;
    }

    public final RegionDownloadState getRegionDownloadState() {
        return this.regionDownloadState;
    }

    public final RegionDownloadType getRegionDownloadType() {
        return this.regionDownloadType;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    public final RegionMetadataV3 getRegionMetadata() {
        return this.regionMetadata;
    }

    public final String getVizDownloadEtag() {
        return this.vizDownloadEtag;
    }

    public int hashCode() {
        return this.metadataVersion.hashCode() + ((this.regionDownloadMetrics.hashCode() + ((this.regionDownloadState.hashCode() + ((this.regionDownloadType.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.regionMetadata.hashCode() * 31, 31, this.vizDownloadEtag), 31, this.navDownloadEtag)) * 31)) * 31)) * 31);
    }

    public final boolean shouldClean() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.regionDownloadState.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 10:
            case 11:
            case 12:
                return false;
            case 7:
            case 8:
            case 9:
                MLog.i$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), "shouldClean returns true because we are in " + this.regionDownloadState + " state", null, null, 12, null);
                return true;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public String toString() {
        RegionMetadataV3 regionMetadataV3 = this.regionMetadata;
        String str = this.vizDownloadEtag;
        String str2 = this.navDownloadEtag;
        RegionDownloadType regionDownloadType = this.regionDownloadType;
        RegionDownloadState regionDownloadState = this.regionDownloadState;
        RegionDownloadMetrics regionDownloadMetrics = this.regionDownloadMetrics;
        String str3 = this.metadataVersion;
        StringBuilder sb = new StringBuilder("RegionDownloadMetadataV3(regionMetadata=");
        sb.append(regionMetadataV3);
        sb.append(", vizDownloadEtag=");
        sb.append(str);
        sb.append(", navDownloadEtag=");
        sb.append(str2);
        sb.append(", regionDownloadType=");
        sb.append(regionDownloadType);
        sb.append(", regionDownloadState=");
        sb.append(regionDownloadState);
        sb.append(", regionDownloadMetrics=");
        sb.append(regionDownloadMetrics);
        sb.append(", metadataVersion=");
        return G$$ExternalSyntheticOutline0.m(sb, str3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
