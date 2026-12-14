package com.swmansion.rnscreens.gamma.tabs.container;

/* JADX INFO: compiled from: TabsNavigationStateObserver.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface TabsNavigationStateObserver {
    void onNavigationStateUpdate(TabsNavigationState tabsNavigationState, boolean z2, boolean z3, TabsActionOrigin tabsActionOrigin);

    void onNavigationStateUpdatePrevented(TabsNavigationState tabsNavigationState, String str);

    void onNavigationStateUpdateRejected(TabsNavigationState tabsNavigationState, TabsNavigationStateUpdateRequest tabsNavigationStateUpdateRequest, TabsNavigationStateRejectionReason tabsNavigationStateRejectionReason);
}
