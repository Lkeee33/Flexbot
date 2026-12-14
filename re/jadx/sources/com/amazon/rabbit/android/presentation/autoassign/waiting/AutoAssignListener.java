package com.amazon.rabbit.android.presentation.autoassign.waiting;

import com.amazon.rabbit.android.presentation.autoassign.AutoAssignContract;
import com.amazon.rabbit.android.presentation.autoassign.grocery.GroceryAutoAssignContract;
import kotlin.Metadata;

/* JADX INFO: compiled from: AutoAssignWaitInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0003H&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/waiting/AutoAssignListener;", "", "onRouteAssigned", "", "onRouteOverride", "onRouteDelayed", "onRouteUnassigned", "onStartScanningButtonClick", "onRouteReady", "contract", "Lcom/amazon/rabbit/android/presentation/autoassign/grocery/GroceryAutoAssignContract;", "onCommingledRouteContinueButtonClicked", "onPickupBlocked", "onShowCallSupportScreen", "onQuickCommerceRouteReady", "Lcom/amazon/rabbit/android/presentation/autoassign/AutoAssignContract;", "onRouteReadySkipToOverview", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AutoAssignListener {
    void onCommingledRouteContinueButtonClicked();

    void onPickupBlocked();

    void onQuickCommerceRouteReady(AutoAssignContract contract);

    void onRouteAssigned();

    void onRouteDelayed();

    void onRouteOverride();

    void onRouteReady(GroceryAutoAssignContract contract);

    void onRouteReadySkipToOverview();

    void onRouteUnassigned();

    void onShowCallSupportScreen();

    void onStartScanningButtonClick();
}
