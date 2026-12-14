package com.amazon.geo.mapsv2.external;

import com.amazon.rabbit.android.messagebroker.GetUserDataMessageEmitterKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: MapsMessageBusReceiverAdapter.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J:\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007H¦@¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geo/mapsv2/external/IMapsMessageBusReceiverAdapter;", "", GetUserDataMessageEmitterKt.SUBSCRIBE, "", "topic", "", "onMessage", "Lkotlin/Function2;", "Lcom/amazon/geo/mapsv2/external/MapsInboundMessage;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IMapsMessageBusReceiverAdapter {
    Object subscribe(String str, Function2<? super MapsInboundMessage, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation);
}
