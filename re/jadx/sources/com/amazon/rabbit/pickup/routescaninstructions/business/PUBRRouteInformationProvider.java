package com.amazon.rabbit.pickup.routescaninstructions.business;

import kotlin.Metadata;

/* JADX INFO: compiled from: PUBRRouteInformationProvider.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/pickup/routescaninstructions/business/PUBRRouteInformationProvider;", "", "getRouteInterval", "", "setDelegate", "delegate", "Lcom/amazon/rabbit/pickup/routescaninstructions/business/PUBRRouteInformationDelegate;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PUBRRouteInformationProvider {
    void getRouteInterval();

    void setDelegate(PUBRRouteInformationDelegate delegate);
}
