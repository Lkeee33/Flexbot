package com.amazon.rabbit.android.presentation.pickup.swa.containerinformation;

import kotlin.Metadata;

/* JADX INFO: compiled from: ContainerInformationInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0007H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0007H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/swa/containerinformation/ContainerInformationListener;", "", "onContainerInformationCompleted", "", "onContainerInformationBack", "onLegacyHelpOptionClickedInInformationScreen", "optionTag", "", "onStopUnpickupable", "stopId", "onCubeOut", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ContainerInformationListener {
    void onContainerInformationBack();

    void onContainerInformationCompleted();

    void onCubeOut(String stopId);

    void onLegacyHelpOptionClickedInInformationScreen(String optionTag);

    void onStopUnpickupable(String stopId);
}
