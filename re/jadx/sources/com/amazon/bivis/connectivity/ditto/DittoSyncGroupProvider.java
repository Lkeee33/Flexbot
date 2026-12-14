package com.amazon.bivis.connectivity.ditto;

import kotlin.Metadata;
import kotlin.UInt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DittoSyncGroupProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/connectivity/ditto/DittoSyncGroupProvider;", "", "syncGroup", "Lkotlin/UInt;", "syncGroup-OGnWXxg", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bivis-connectivity-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DittoSyncGroupProvider {
    /* JADX INFO: renamed from: syncGroup-OGnWXxg, reason: not valid java name */
    Object m10711syncGroupOGnWXxg(Continuation<? super UInt> continuation);
}
