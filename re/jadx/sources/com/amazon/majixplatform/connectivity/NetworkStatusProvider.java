package com.amazon.majixplatform.connectivity;

import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentMetrics;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: NetworkStatusProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/majixplatform/connectivity/NetworkStatusProvider;", "", LicensePlateEnrollmentMetrics.DESCRIPTION_CONNECTIVITY, "Lcom/amazon/majixplatform/connectivity/ConnectivityState;", "cellularSignal", "Lcom/amazon/majixplatform/connectivity/CellularSignalState;", "metricSnapshot", "Lcom/amazon/majixplatform/connectivity/NetworkMetricSnapshot;", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NetworkStatusProvider {

    /* JADX INFO: compiled from: NetworkStatusProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static NetworkMetricSnapshot metricSnapshot(NetworkStatusProvider networkStatusProvider) {
            return NetworkStatusProvider.super.metricSnapshot();
        }
    }

    /* JADX INFO: compiled from: NetworkStatusProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Reachability.values().length];
            try {
                iArr[Reachability.WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Reachability.CELLULAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Reachability.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Reachability.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    CellularSignalState cellularSignal();

    ConnectivityState connectivity();

    default NetworkMetricSnapshot metricSnapshot() {
        String str;
        ConnectivityState connectivityStateConnectivity = connectivity();
        boolean zIsConnected = connectivityStateConnectivity.isConnected();
        int i2 = WhenMappings.$EnumSwitchMapping$0[connectivityStateConnectivity.getReachability().ordinal()];
        if (i2 == 1) {
            str = "WIFI";
        } else if (i2 == 2) {
            str = "MOBILE";
        } else if (i2 == 3) {
            str = "";
        } else {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            str = "UNKNOWN";
        }
        return new NetworkMetricSnapshot(zIsConnected, str, cellularSignal());
    }
}
