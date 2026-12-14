package com.amazon.geospatial.offline.shared;

import com.amazon.majixplatform.util.DownloadNetworkService;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RegionAssetType.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\t"}, d2 = {"Lcom/amazon/geospatial/offline/shared/RegionAssetType;", "", "<init>", "(Ljava/lang/String;I)V", "MAP_PACK", "NAV_PACK", "TILE_PACK", "toNetworkService", "Lcom/amazon/majixplatform/util/DownloadNetworkService;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RegionAssetType {
    MAP_PACK,
    NAV_PACK,
    TILE_PACK;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: RegionAssetType.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RegionAssetType.values().length];
            try {
                iArr[RegionAssetType.MAP_PACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RegionAssetType.NAV_PACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RegionAssetType.TILE_PACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<RegionAssetType> getEntries() {
        return $ENTRIES;
    }

    public final DownloadNetworkService toNetworkService() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            return DownloadNetworkService.MAPPACK;
        }
        if (i2 == 2) {
            return DownloadNetworkService.NAVPACK;
        }
        if (i2 == 3) {
            return DownloadNetworkService.TILEPACK;
        }
        throw new NoWhenBranchMatchedException();
    }
}
