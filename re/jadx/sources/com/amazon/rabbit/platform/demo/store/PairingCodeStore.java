package com.amazon.rabbit.platform.demo.store;

import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazon.rabbit.platform.demo.models.PairingCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PairingCodeStore.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000b\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0004¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/demo/store/PairingCodeStore;", "", "hasPairingCode", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "store", "", EzetapConstants.CODE, "Lcom/amazon/rabbit/platform/demo/models/PairingCode;", "(Lcom/amazon/rabbit/platform/demo/models/PairingCode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrieve", "clear", "RabbitPlatformDemoLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PairingCodeStore {
    Object clear(Continuation<? super Unit> continuation);

    Object hasPairingCode(Continuation<? super Boolean> continuation);

    Object retrieve(Continuation<? super PairingCode> continuation);

    Object store(PairingCode pairingCode, Continuation<? super Unit> continuation);
}
