package com.amazon.rabbit.android.onroad.utdagent;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: UTDAgentHandler.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H¦@¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\rJ.\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u0011\u0010\n¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/utdagent/UTDAgentHandler;", "", "initiateUTDAgent", "Lkotlin/Result;", "Lcom/amazon/rabbit/android/onroad/utdagent/UTDAgentResponse;", "stopId", "", "substopId", "reason", "initiateUTDAgent-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkActiveChat", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markSubstopUTD", "", "reasonCode", "markSubstopUTD-BWLJW6A", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UTDAgentHandler {

    /* JADX INFO: compiled from: UTDAgentHandler.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: initiateUTDAgent-BWLJW6A$default, reason: not valid java name */
    static /* synthetic */ Object m16991initiateUTDAgentBWLJW6A$default(UTDAgentHandler uTDAgentHandler, String str, String str2, String str3, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initiateUTDAgent-BWLJW6A");
        }
        if ((i2 & 4) != 0) {
            str3 = "customer_not_available";
        }
        return uTDAgentHandler.mo16992initiateUTDAgentBWLJW6A(str, str2, str3, continuation);
    }

    Object checkActiveChat(String str, Continuation<? super Boolean> continuation);

    /* JADX INFO: renamed from: initiateUTDAgent-BWLJW6A, reason: not valid java name */
    Object mo16992initiateUTDAgentBWLJW6A(String str, String str2, String str3, Continuation<? super Result<UTDAgentResponse>> continuation);

    /* JADX INFO: renamed from: markSubstopUTD-BWLJW6A, reason: not valid java name */
    Object mo16993markSubstopUTDBWLJW6A(String str, String str2, String str3, Continuation<? super Result<Unit>> continuation);
}
