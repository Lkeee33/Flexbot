package com.amazon.geostudio.sdk.adapter;

import com.amazon.geostudio.sdk.bridge.Message;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Adapter.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\nR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geostudio/sdk/adapter/Adapter;", "", "namespace", "", "getNamespace", "()Ljava/lang/String;", "handleRequest", "Lcom/amazon/geostudio/sdk/adapter/HandleResult;", "message", "Lcom/amazon/geostudio/sdk/bridge/Message;", "(Lcom/amazon/geostudio/sdk/bridge/Message;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Adapter {
    String getNamespace();

    Object handleRequest(Message message, Continuation<? super HandleResult> continuation);
}
