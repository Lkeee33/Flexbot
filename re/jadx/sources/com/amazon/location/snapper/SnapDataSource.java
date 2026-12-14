package com.amazon.location.snapper;

import com.amazon.geo.client.navigation.ECSnapDataSource;
import com.amazon.geospatial.offline.styles.OfflineStyleProviderImpl;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SnapDataSource.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\bj\u0002\b\u0004j\u0002\b\u0005¨\u0006\n"}, d2 = {"Lcom/amazon/location/snapper/SnapDataSource;", "", "<init>", "(Ljava/lang/String;I)V", "Online", OfflineStyleProviderImpl.OFFLINE_STATUS, "toECSnapDataSource", "Lcom/amazon/geo/client/navigation/ECSnapDataSource;", "toECSnapDataSource$LocationAndroidSDK_release", "Companion", "LocationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SnapDataSource {
    Online,
    Offline;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: SnapDataSource.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/location/snapper/SnapDataSource$Companion;", "", "<init>", "()V", "fromECSnapDataSource", "Lcom/amazon/location/snapper/SnapDataSource;", "ecSnapDataSource", "Lcom/amazon/geo/client/navigation/ECSnapDataSource;", "fromECSnapDataSource$LocationAndroidSDK_release", "LocationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: SnapDataSource.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ECSnapDataSource.values().length];
                try {
                    iArr[ECSnapDataSource.ONLINE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ECSnapDataSource.OFFLINE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SnapDataSource fromECSnapDataSource$LocationAndroidSDK_release(ECSnapDataSource ecSnapDataSource) {
            Intrinsics.checkNotNullParameter(ecSnapDataSource, "ecSnapDataSource");
            int i2 = WhenMappings.$EnumSwitchMapping$0[ecSnapDataSource.ordinal()];
            if (i2 == 1) {
                return SnapDataSource.Online;
            }
            if (i2 == 2) {
                return SnapDataSource.Offline;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: SnapDataSource.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SnapDataSource.values().length];
            try {
                iArr[SnapDataSource.Online.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SnapDataSource.Offline.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<SnapDataSource> getEntries() {
        return $ENTRIES;
    }

    public final ECSnapDataSource toECSnapDataSource$LocationAndroidSDK_release() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            return ECSnapDataSource.ONLINE;
        }
        if (i2 == 2) {
            return ECSnapDataSource.OFFLINE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
