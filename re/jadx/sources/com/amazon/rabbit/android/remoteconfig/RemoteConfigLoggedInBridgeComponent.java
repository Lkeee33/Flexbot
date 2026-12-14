package com.amazon.rabbit.android.remoteconfig;

import androidx.lifecycle.ProcessLifecycleOwner;
import com.amazon.rabbit.remoteconfig.ElapsedRealtimeClock;
import com.amazon.rabbit.remoteconfig.lifecycle.AppLifecycleState;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: RemoteConfigLoggedInBridgeComponent.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0017J\b\u0010\u0005\u001a\u00020\u0006H\u0017¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/remoteconfig/RemoteConfigLoggedInBridgeComponent;", "", "provideAppLifecycleState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/rabbit/remoteconfig/lifecycle/AppLifecycleState;", "provideElapsedRealtimeClock", "Lcom/amazon/rabbit/remoteconfig/ElapsedRealtimeClock;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RemoteConfigLoggedInBridgeComponent {

    /* JADX INFO: compiled from: RemoteConfigLoggedInBridgeComponent.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static StateFlow<AppLifecycleState> provideAppLifecycleState(RemoteConfigLoggedInBridgeComponent remoteConfigLoggedInBridgeComponent) {
            return RemoteConfigLoggedInBridgeComponent.super.provideAppLifecycleState();
        }

        @Deprecated
        public static ElapsedRealtimeClock provideElapsedRealtimeClock(RemoteConfigLoggedInBridgeComponent remoteConfigLoggedInBridgeComponent) {
            return RemoteConfigLoggedInBridgeComponent.super.provideElapsedRealtimeClock();
        }
    }

    default StateFlow<AppLifecycleState> provideAppLifecycleState() {
        return new AppLifecycleStateProvider(ProcessLifecycleOwner.INSTANCE.get()).getState();
    }

    default ElapsedRealtimeClock provideElapsedRealtimeClock() {
        return new RemoteConfigLoggedInBridgeComponent$$ExternalSyntheticLambda0();
    }
}
