package com.amazon.geospatial.offline.ui;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfflineRegionHeaderSectionOrderEnum.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/amazon/geospatial/offline/ui/OfflineRegionHeaderSectionOrderEnum;", "", "intCode", "", "<init>", "(Ljava/lang/String;II)V", "getIntCode", "()I", "RECOMMENDED", "NEEDS_UPDATE", "DOWNLOADED", "PENDING_AND_INPROGRESS_DOWNLOAD", "NOT_DOWNLOADED", "Companion", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum OfflineRegionHeaderSectionOrderEnum {
    RECOMMENDED(0),
    NEEDS_UPDATE(1),
    DOWNLOADED(2),
    PENDING_AND_INPROGRESS_DOWNLOAD(3),
    NOT_DOWNLOADED(4);

    private final int intCode;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: OfflineRegionHeaderSectionOrderEnum.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geospatial/offline/ui/OfflineRegionHeaderSectionOrderEnum$Companion;", "", "<init>", "()V", "fromRegionStateEnum", "Lcom/amazon/geospatial/offline/ui/OfflineRegionHeaderSectionOrderEnum;", "state", "Lcom/amazon/geospatial/offline/ui/OfflineRegionStateEnum;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: OfflineRegionHeaderSectionOrderEnum.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[OfflineRegionStateEnum.values().length];
                try {
                    iArr[OfflineRegionStateEnum.UNKNOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[OfflineRegionStateEnum.DOWNLOADED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[OfflineRegionStateEnum.DELETING.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[OfflineRegionStateEnum.IN_PROGRESS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[OfflineRegionStateEnum.PAUSED.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[OfflineRegionStateEnum.PENDING_DOWNLOAD.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[OfflineRegionStateEnum.PROCESSING.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[OfflineRegionStateEnum.NEEDS_UPDATE.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[OfflineRegionStateEnum.NOT_DOWNLOADED.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[OfflineRegionStateEnum.RECOMMENDED.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final OfflineRegionHeaderSectionOrderEnum fromRegionStateEnum(OfflineRegionStateEnum state) {
            Intrinsics.checkNotNullParameter(state, "state");
            switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    return OfflineRegionHeaderSectionOrderEnum.DOWNLOADED;
                case 4:
                case 5:
                case 6:
                case 7:
                    return OfflineRegionHeaderSectionOrderEnum.PENDING_AND_INPROGRESS_DOWNLOAD;
                case 8:
                    return OfflineRegionHeaderSectionOrderEnum.NEEDS_UPDATE;
                case 9:
                    return OfflineRegionHeaderSectionOrderEnum.NOT_DOWNLOADED;
                case 10:
                    return OfflineRegionHeaderSectionOrderEnum.RECOMMENDED;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    OfflineRegionHeaderSectionOrderEnum(int i2) {
        this.intCode = i2;
    }

    public static EnumEntries<OfflineRegionHeaderSectionOrderEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getIntCode() {
        return this.intCode;
    }
}
