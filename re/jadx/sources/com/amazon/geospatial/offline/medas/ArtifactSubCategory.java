package com.amazon.geospatial.offline.medas;

import androidx.annotation.Keep;
import com.amazon.geospatial.offline.shared.RegionAssetType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: MedasArtifactResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\t"}, d2 = {"Lcom/amazon/geospatial/offline/medas/ArtifactSubCategory;", "", "<init>", "(Ljava/lang/String;I)V", "MAP_PACK", "NAV_PACK", "TILE_PACK", "toAsset", "Lcom/amazon/geospatial/offline/shared/RegionAssetType;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ArtifactSubCategory {
    MAP_PACK,
    NAV_PACK,
    TILE_PACK;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: MedasArtifactResponse.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ArtifactSubCategory.values().length];
            try {
                iArr[ArtifactSubCategory.MAP_PACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ArtifactSubCategory.NAV_PACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ArtifactSubCategory.TILE_PACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<ArtifactSubCategory> getEntries() {
        return $ENTRIES;
    }

    public final RegionAssetType toAsset() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            return RegionAssetType.MAP_PACK;
        }
        if (i2 == 2) {
            return RegionAssetType.NAV_PACK;
        }
        if (i2 == 3) {
            return RegionAssetType.TILE_PACK;
        }
        throw new NoWhenBranchMatchedException();
    }
}
