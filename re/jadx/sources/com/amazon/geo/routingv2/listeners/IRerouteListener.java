package com.amazon.geo.routingv2.listeners;

import com.amazon.geo.client.navigation.RerouteUpdate;
import kotlin.Metadata;

/* JADX INFO: compiled from: IRerouteListener.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/geo/routingv2/listeners/IRerouteListener;", "Lcom/amazon/geo/routingv2/listeners/BaseListener;", "onRerouteUpdate", "", "rerouteUpdate", "Lcom/amazon/geo/client/navigation/RerouteUpdate;", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IRerouteListener extends BaseListener {
    void onRerouteUpdate(RerouteUpdate rerouteUpdate);
}
