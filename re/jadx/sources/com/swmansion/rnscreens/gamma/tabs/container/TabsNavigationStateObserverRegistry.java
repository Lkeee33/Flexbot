package com.swmansion.rnscreens.gamma.tabs.container;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TabsNavigationStateObserverRegistry.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/container/TabsNavigationStateObserverRegistry;", "", "<init>", "()V", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TabsNavigationStateObserverRegistry {
    public boolean isEmitting;
    public final ArrayList observers = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit emitOnNavigationStateUpdate$lambda$0(TabsNavigationState tabsNavigationState, boolean z2, boolean z3, TabsActionOrigin tabsActionOrigin, TabsNavigationStateObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        observer.onNavigationStateUpdate(tabsNavigationState, z2, z3, tabsActionOrigin);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit emitOnNavigationStateUpdatePrevented$lambda$0(TabsNavigationState tabsNavigationState, String str, TabsNavigationStateObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        observer.onNavigationStateUpdatePrevented(tabsNavigationState, str);
        return Unit.INSTANCE;
    }

    private static final Unit emitOnNavigationStateUpdateRejected$lambda$0(TabsNavigationState tabsNavigationState, TabsNavigationStateUpdateRequest tabsNavigationStateUpdateRequest, TabsNavigationStateRejectionReason tabsNavigationStateRejectionReason, TabsNavigationStateObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        observer.onNavigationStateUpdateRejected(tabsNavigationState, tabsNavigationStateUpdateRequest, tabsNavigationStateRejectionReason);
        return Unit.INSTANCE;
    }

    public final void emitOnNavigationStateUpdateRejected(TabsNavigationState currentNavState, TabsNavigationStateUpdateRequest rejectedRequest, TabsNavigationStateRejectionReason reason) {
        Intrinsics.checkNotNullParameter(currentNavState, "currentNavState");
        Intrinsics.checkNotNullParameter(rejectedRequest, "rejectedRequest");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.isEmitting) {
            throw new IllegalStateException("[RNScreens] Recursive emission on TabsNavigationStateObserverRegistry");
        }
        this.isEmitting = true;
        try {
            Iterator it = this.observers.iterator();
            while (it.hasNext()) {
                emitOnNavigationStateUpdateRejected$lambda$0(currentNavState, rejectedRequest, reason, (TabsNavigationStateObserver) it.next());
            }
            this.isEmitting = false;
        } catch (Throwable th) {
            this.isEmitting = false;
            throw th;
        }
    }
}
