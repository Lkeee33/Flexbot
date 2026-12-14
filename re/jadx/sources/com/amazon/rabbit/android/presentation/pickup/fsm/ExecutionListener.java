package com.amazon.rabbit.android.presentation.pickup.fsm;

import com.amazon.rabbit.android.onroad.core.stops.StopKeysAndSubstopKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: FSMPickupBuilder.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/ExecutionListener;", "", "onInvalidStopAndTransportRequestList", "", "onStartPackageScanning", LaunchSecureDeliveryWorkflowStateMachineActivity.STOP_KEYS_EXTRA, "Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ExecutionListener {
    void onInvalidStopAndTransportRequestList();

    void onStartPackageScanning(StopKeysAndSubstopKeys stopKeysAndSubstopKeys);
}
