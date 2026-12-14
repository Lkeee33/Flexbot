package com.amazon.navigation.sdk;

import com.amazon.geo.routingv2.elcamino.ElCaminoContextHolder;
import com.amazon.nav.navigation.NavigationContext;
import com.amazon.nav.onroadevents.OnRoadEventsManager;
import com.amazon.navigation.sdk.onroadevents.OnRoadEventsManagerAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationContextImpl.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/navigation/sdk/NavigationContextImpl;", "Lcom/amazon/nav/navigation/NavigationContext;", "ecContext", "Lcom/amazon/geo/routingv2/elcamino/ElCaminoContextHolder;", "<init>", "(Lcom/amazon/geo/routingv2/elcamino/ElCaminoContextHolder;)V", "sdkOnRoadEventsManager", "Lcom/amazon/nav/onroadevents/OnRoadEventsManager;", "onRoadEventsManager", "getOnRoadEventsManager", "()Lcom/amazon/nav/onroadevents/OnRoadEventsManager;", "NavigationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigationContextImpl implements NavigationContext {
    private ElCaminoContextHolder ecContext;
    private OnRoadEventsManager sdkOnRoadEventsManager;

    public NavigationContextImpl(ElCaminoContextHolder ecContext) {
        Intrinsics.checkNotNullParameter(ecContext, "ecContext");
        this.ecContext = ecContext;
        this.sdkOnRoadEventsManager = new OnRoadEventsManagerAdapter(ecContext.getOnRoadEventsManager());
    }

    @Override // com.amazon.nav.navigation.NavigationContext
    /* JADX INFO: renamed from: getOnRoadEventsManager, reason: from getter */
    public OnRoadEventsManager getSdkOnRoadEventsManager() {
        return this.sdkOnRoadEventsManager;
    }
}
