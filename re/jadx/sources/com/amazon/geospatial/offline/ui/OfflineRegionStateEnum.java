package com.amazon.geospatial.offline.ui;

import com.amazon.geospatial.offline.OfflineRegionState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfflineRegionStateEnum.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/amazon/geospatial/offline/ui/OfflineRegionStateEnum;", "", "intCode", "", "<init>", "(Ljava/lang/String;II)V", "getIntCode", "()I", "UNKNOWN", "DOWNLOADED", "IN_PROGRESS", "DELETING", "PENDING_DOWNLOAD", "NOT_DOWNLOADED", "NEEDS_UPDATE", "PAUSED", "RECOMMENDED", "PROCESSING", "Companion", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum OfflineRegionStateEnum {
    UNKNOWN(0),
    DOWNLOADED(1),
    IN_PROGRESS(2),
    DELETING(3),
    PENDING_DOWNLOAD(4),
    NOT_DOWNLOADED(5),
    NEEDS_UPDATE(6),
    PAUSED(7),
    RECOMMENDED(8),
    PROCESSING(9);

    private final int intCode;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: OfflineRegionStateEnum.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geospatial/offline/ui/OfflineRegionStateEnum$Companion;", "", "<init>", "()V", "fromRegionState", "Lcom/amazon/geospatial/offline/ui/OfflineRegionStateEnum;", "state", "Lcom/amazon/geospatial/offline/OfflineRegionState;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: OfflineRegionStateEnum.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[OfflineRegionState.values().length];
                try {
                    iArr[OfflineRegionState.DOWNLOADED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[OfflineRegionState.OBSOLETE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[OfflineRegionState.NEEDS_UPDATE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[OfflineRegionState.INCOMPLETE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[OfflineRegionState.IN_PROGRESS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[OfflineRegionState.PENDING_DOWNLOAD.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[OfflineRegionState.NOT_DOWNLOADED.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[OfflineRegionState.UNKNOWN.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[OfflineRegionState.DELETING.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[OfflineRegionState.PAUSED.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[OfflineRegionState.CANCELING.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[OfflineRegionState.FAILED.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[OfflineRegionState.RECOMMENDED.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final OfflineRegionStateEnum fromRegionState(OfflineRegionState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
                case 1:
                case 2:
                    return OfflineRegionStateEnum.DOWNLOADED;
                case 3:
                case 4:
                    return OfflineRegionStateEnum.NEEDS_UPDATE;
                case 5:
                    return OfflineRegionStateEnum.IN_PROGRESS;
                case 6:
                    return OfflineRegionStateEnum.PENDING_DOWNLOAD;
                case 7:
                    return OfflineRegionStateEnum.NOT_DOWNLOADED;
                case 8:
                    return OfflineRegionStateEnum.UNKNOWN;
                case 9:
                    return OfflineRegionStateEnum.DELETING;
                case 10:
                    return OfflineRegionStateEnum.PAUSED;
                case 11:
                    return OfflineRegionStateEnum.DELETING;
                case 12:
                    return OfflineRegionStateEnum.IN_PROGRESS;
                case 13:
                    return OfflineRegionStateEnum.RECOMMENDED;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    OfflineRegionStateEnum(int i2) {
        this.intCode = i2;
    }

    public static EnumEntries<OfflineRegionStateEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getIntCode() {
        return this.intCode;
    }
}
