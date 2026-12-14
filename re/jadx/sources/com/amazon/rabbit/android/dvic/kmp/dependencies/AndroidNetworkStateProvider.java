package com.amazon.rabbit.android.dvic.kmp.dependencies;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.util.NetworkStateProvider;
import com.amazon.rabbit.android.util.NetworkUtils;
import com.amazon.rabbit.dvic.kmp.dependencies.DvicNetworkStateProvider;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidNetworkStateProvider.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/dvic/kmp/dependencies/AndroidNetworkStateProvider;", "Lcom/amazon/rabbit/dvic/kmp/dependencies/DvicNetworkStateProvider;", "provider", "Lcom/amazon/rabbit/android/dvic/util/NetworkStateProvider;", "<init>", "(Lcom/amazon/rabbit/android/dvic/util/NetworkStateProvider;)V", "cellularDataState", "Lcom/amazon/rabbit/dvic/kmp/dependencies/DvicNetworkStateProvider$NetworkState;", "getCellularDataState", "()Lcom/amazon/rabbit/dvic/kmp/dependencies/DvicNetworkStateProvider$NetworkState;", "wifiState", "getWifiState", "hasDataConnectivity", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AndroidNetworkStateProvider implements DvicNetworkStateProvider {
    public static final int $stable = 8;
    private final NetworkStateProvider provider;

    /* JADX INFO: compiled from: AndroidNetworkStateProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[NetworkUtils.CellularState.values().length];
            try {
                iArr[NetworkUtils.CellularState.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkUtils.CellularState.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetworkUtils.CellularState.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[NetworkUtils.WifiState.values().length];
            try {
                iArr2[NetworkUtils.WifiState.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[NetworkUtils.WifiState.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[NetworkUtils.WifiState.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public AndroidNetworkStateProvider(NetworkStateProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.provider = provider;
    }

    @Override // com.amazon.rabbit.dvic.kmp.dependencies.DvicNetworkStateProvider
    public DvicNetworkStateProvider.NetworkState getCellularDataState() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.provider.getCellularDataState().ordinal()];
        if (i2 == 1) {
            return DvicNetworkStateProvider.NetworkState.ENABLED;
        }
        if (i2 == 2) {
            return DvicNetworkStateProvider.NetworkState.DISABLED;
        }
        if (i2 == 3) {
            return DvicNetworkStateProvider.NetworkState.UNKNOWN;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.amazon.rabbit.dvic.kmp.dependencies.DvicNetworkStateProvider
    public DvicNetworkStateProvider.NetworkState getWifiState() {
        int i2 = WhenMappings.$EnumSwitchMapping$1[this.provider.getWifiState().ordinal()];
        if (i2 == 1) {
            return DvicNetworkStateProvider.NetworkState.ENABLED;
        }
        if (i2 == 2) {
            return DvicNetworkStateProvider.NetworkState.DISABLED;
        }
        if (i2 == 3) {
            return DvicNetworkStateProvider.NetworkState.UNKNOWN;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.amazon.rabbit.dvic.kmp.dependencies.DvicNetworkStateProvider
    public boolean hasDataConnectivity() {
        return this.provider.hasDataConnectivity();
    }
}
