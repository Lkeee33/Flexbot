package com.amazon.lastmile.navigation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationState.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"isNavigationActive", "", "Lcom/amazon/lastmile/navigation/NavigationState;", "navigation-service-public.release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class NavigationStateKt {
    public static final boolean isNavigationActive(NavigationState navigationState) {
        Intrinsics.checkNotNullParameter(navigationState, "<this>");
        return (navigationState instanceof NavigationState.Navigating) || (navigationState instanceof NavigationState.Arriving);
    }
}
