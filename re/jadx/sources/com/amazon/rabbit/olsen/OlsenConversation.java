package com.amazon.rabbit.olsen;

import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: OlsenConversation.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J4\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH¦@¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0013H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\b¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/olsen/OlsenConversation;", "", "conversationId", "", "getConversationId", "()Ljava/lang/String;", "isActive", "", "()Z", "sendQuery", "Lkotlin/Result;", "", "Lcom/amazon/rabbit/olsen/Part;", "parts", "context", "Lkotlinx/serialization/json/JsonObject;", "sendQuery-0E7RQCE", "(Ljava/util/List;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "end", "", "client-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OlsenConversation {

    /* JADX INFO: compiled from: OlsenConversation.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: sendQuery-0E7RQCE$default, reason: not valid java name */
    static /* synthetic */ Object m19315sendQuery0E7RQCE$default(OlsenConversation olsenConversation, List list, JsonObject jsonObject, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendQuery-0E7RQCE");
        }
        if ((i2 & 2) != 0) {
            jsonObject = new JsonObject(MapsKt__MapsKt.emptyMap());
        }
        return olsenConversation.mo19316sendQuery0E7RQCE(list, jsonObject, continuation);
    }

    void end();

    String getConversationId();

    boolean isActive();

    /* JADX INFO: renamed from: sendQuery-0E7RQCE, reason: not valid java name */
    Object mo19316sendQuery0E7RQCE(List<? extends Part> list, JsonObject jsonObject, Continuation<? super Result<? extends List<? extends Part>>> continuation);
}
