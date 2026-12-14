package com.amazon.rabbit.android.presentation.pickup.swa.containermanualinput;

import kotlin.Metadata;

/* JADX INFO: compiled from: ContainerManualInputInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000bH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000bH&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/swa/containermanualinput/ContainerManualInputListener;", "", "onContainerManualInputCompleted", "", "numContainers", "", "executionType", "Lcom/amazon/rabbit/android/presentation/pickup/swa/containermanualinput/ContainerManualInputExecutionType;", "onContainerManualInputBack", "onLegacyHelpOptionClickedInManualInputScreen", "optionTag", "", "onStopUnpickupable", "stopId", "onCubeOut", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ContainerManualInputListener {
    void onContainerManualInputBack(ContainerManualInputExecutionType executionType);

    void onContainerManualInputCompleted(int numContainers, ContainerManualInputExecutionType executionType);

    void onCubeOut(String stopId);

    void onLegacyHelpOptionClickedInManualInputScreen(String optionTag);

    void onStopUnpickupable(String stopId);
}
