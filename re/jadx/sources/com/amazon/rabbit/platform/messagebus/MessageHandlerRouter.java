package com.amazon.rabbit.platform.messagebus;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.brics.Interactor;
import com.amazon.rabbit.brics.Router;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageHandlerBuilder.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/platform/messagebus/MessageHandlerRouter;", "I", "Lcom/amazon/rabbit/brics/Interactor;", "Lcom/amazon/rabbit/brics/Router;", "interactor", "<init>", "(Lcom/amazon/rabbit/brics/Interactor;)V", "handle", "", "message", "Lcom/amazon/rabbit/platform/messagebus/Message;", "(Lcom/amazon/rabbit/platform/messagebus/Message;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MessageHandlerRouter<I extends Interactor> extends Router<I> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MessageHandlerRouter(I interactor) {
        super(interactor, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(interactor, "interactor");
    }

    public abstract Object handle(Message message, Continuation<? super Unit> continuation);
}
