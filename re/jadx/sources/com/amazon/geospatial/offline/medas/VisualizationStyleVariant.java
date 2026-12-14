package com.amazon.geospatial.offline.medas;

import androidx.annotation.Keep;
import com.amazon.geospatial.offline.OfflineStyle;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: MedasArtifactResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\f"}, d2 = {"Lcom/amazon/geospatial/offline/medas/VisualizationStyleVariant;", "", "<init>", "(Ljava/lang/String;I)V", "PRIMARY", "PRIMARY_LARGE", "DARK", "DARK_LARGE", "LOWMEM", "EXPERIMENTAL", "toOfflineVariant", "Lcom/amazon/geospatial/offline/OfflineStyle$Variant;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum VisualizationStyleVariant {
    PRIMARY,
    PRIMARY_LARGE,
    DARK,
    DARK_LARGE,
    LOWMEM,
    EXPERIMENTAL;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: MedasArtifactResponse.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VisualizationStyleVariant.values().length];
            try {
                iArr[VisualizationStyleVariant.PRIMARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VisualizationStyleVariant.PRIMARY_LARGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VisualizationStyleVariant.DARK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VisualizationStyleVariant.DARK_LARGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VisualizationStyleVariant.EXPERIMENTAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[VisualizationStyleVariant.LOWMEM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<VisualizationStyleVariant> getEntries() {
        return $ENTRIES;
    }

    public final OfflineStyle.Variant toOfflineVariant() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return OfflineStyle.Variant.PRIMARY;
            case 2:
                return OfflineStyle.Variant.PRIMARY_LARGE;
            case 3:
                return OfflineStyle.Variant.DARK;
            case 4:
                return OfflineStyle.Variant.DARK_LARGE;
            case 5:
                return OfflineStyle.Variant.EXPERIMENTAL;
            case 6:
                return OfflineStyle.Variant.LOWMEM;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
