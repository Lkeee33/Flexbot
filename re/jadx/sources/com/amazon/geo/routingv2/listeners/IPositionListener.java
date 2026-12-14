package com.amazon.geo.routingv2.listeners;

import com.amazon.geo.client.navigation.PositionUpdate;
import kotlin.Metadata;

/* JADX INFO: compiled from: IPositionListener.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/geo/routingv2/listeners/IPositionListener;", "Lcom/amazon/geo/routingv2/listeners/BaseListener;", "onPositionUpdate", "", "positionUpdate", "Lcom/amazon/geo/client/navigation/PositionUpdate;", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IPositionListener extends BaseListener {
    void onPositionUpdate(PositionUpdate positionUpdate);
}
