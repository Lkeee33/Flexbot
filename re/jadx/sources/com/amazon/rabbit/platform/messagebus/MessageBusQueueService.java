package com.amazon.rabbit.platform.messagebus;

import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: MessageBus.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\fJ<\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014JP\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fH¦@¢\u0006\u0004\b\u0013\u0010\u0019JI\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJA\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\t2\u0006\u0010\u000e\u001a\u00020\r2\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u001d\u0010\u0006R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/messagebus/MessageBusQueueService;", "", "Lcom/amazon/rabbit/platform/messagebus/Message;", "message", "Lcom/amazon/rabbit/platform/messagebus/MessageId;", "enqueue", "(Lcom/amazon/rabbit/platform/messagebus/Message;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/Deferred;", "enqueueAsync", "(Lcom/amazon/rabbit/platform/messagebus/Message;Lkotlinx/coroutines/CoroutineScope;)Lkotlinx/coroutines/Deferred;", "(Lcom/amazon/rabbit/platform/messagebus/Message;)Lkotlinx/coroutines/Deferred;", "", "topic", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "dequeue", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "count", "", "nonBlocking", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dequeueAsync", "(Ljava/lang/String;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/Deferred;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/Deferred;", "requestAndResponse", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/rabbit/platform/messagebus/MessageBusState;", "getReadinessStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "readinessStateFlow", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MessageBusQueueService {

    /* JADX INFO: compiled from: MessageBus.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Object dequeue(MessageBusQueueService messageBusQueueService, String str, Function2<? super Message, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
            return MessageBusQueueService.super.dequeue(str, function2, continuation);
        }

        @Deprecated
        public static Deferred<Unit> dequeueAsync(MessageBusQueueService messageBusQueueService, String topic, Function2<? super Message, ? super Continuation<? super Unit>, ? extends Object> callback) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(callback, "callback");
            return MessageBusQueueService.super.dequeueAsync(topic, callback);
        }

        @Deprecated
        public static Deferred<Unit> dequeueAsync(MessageBusQueueService messageBusQueueService, String topic, CoroutineScope scope, Function2<? super Message, ? super Continuation<? super Unit>, ? extends Object> callback) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(scope, "scope");
            Intrinsics.checkNotNullParameter(callback, "callback");
            return MessageBusQueueService.super.dequeueAsync(topic, scope, callback);
        }

        @Deprecated
        public static Deferred<MessageId> enqueueAsync(MessageBusQueueService messageBusQueueService, Message message) throws Exception {
            Intrinsics.checkNotNullParameter(message, "message");
            return MessageBusQueueService.super.enqueueAsync(message);
        }

        @Deprecated
        public static Deferred<MessageId> enqueueAsync(MessageBusQueueService messageBusQueueService, Message message, CoroutineScope scope) throws Exception {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(scope, "scope");
            return MessageBusQueueService.super.enqueueAsync(message, scope);
        }
    }

    /* JADX INFO: renamed from: com.amazon.rabbit.platform.messagebus.MessageBusQueueService$dequeueAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: MessageBus.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.rabbit.platform.messagebus.MessageBusQueueService$dequeueAsync$1", f = "MessageBus.kt", i = {}, l = {231}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Message, Continuation<? super Unit>, Object> $callback;
        final /* synthetic */ String $topic;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(String str, Function2<? super Message, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$topic = str;
            this.$callback = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MessageBusQueueService.this.new AnonymousClass1(this.$topic, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                MessageBusQueueService messageBusQueueService = MessageBusQueueService.this;
                String str = this.$topic;
                Function2<Message, Continuation<? super Unit>, Object> function2 = this.$callback;
                this.label = 1;
                if (messageBusQueueService.dequeue(str, function2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.amazon.rabbit.platform.messagebus.MessageBusQueueService$enqueueAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MessageBus.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/amazon/rabbit/platform/messagebus/MessageId;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.rabbit.platform.messagebus.MessageBusQueueService$enqueueAsync$1", f = "MessageBus.kt", i = {}, l = {184}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    public static final class C26491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MessageId>, Object> {
        final /* synthetic */ Message $message;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26491(Message message, Continuation<? super C26491> continuation) {
            super(2, continuation);
            this.$message = message;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MessageBusQueueService.this.new C26491(this.$message, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MessageId> continuation) {
            return ((C26491) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            MessageBusQueueService messageBusQueueService = MessageBusQueueService.this;
            Message message = this.$message;
            this.label = 1;
            Object objEnqueue = messageBusQueueService.enqueue(message, this);
            return objEnqueue == coroutine_suspended ? coroutine_suspended : objEnqueue;
        }
    }

    static /* synthetic */ Object dequeue$suspendImpl(MessageBusQueueService messageBusQueueService, String str, Function2<? super Message, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objDequeue = messageBusQueueService.dequeue(str, null, null, function2, continuation);
        return objDequeue == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDequeue : Unit.INSTANCE;
    }

    Object dequeue(String str, Integer num, Boolean bool, Function2<? super Message, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation);

    default Object dequeue(String str, Function2<? super Message, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        return dequeue$suspendImpl(this, str, function2, continuation);
    }

    default Deferred<Unit> dequeueAsync(String topic, Function2<? super Message, ? super Continuation<? super Unit>, ? extends Object> callback) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return dequeueAsync(topic, GlobalScope.INSTANCE, callback);
    }

    default Deferred<Unit> dequeueAsync(String topic, CoroutineScope scope, Function2<? super Message, ? super Continuation<? super Unit>, ? extends Object> callback) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return BuildersKt__Builders_commonKt.async$default(scope, null, null, new AnonymousClass1(topic, callback, null), 3, null);
    }

    Object enqueue(Message message, Continuation<? super MessageId> continuation) throws Exception;

    default Deferred<MessageId> enqueueAsync(Message message) throws Exception {
        Intrinsics.checkNotNullParameter(message, "message");
        return enqueueAsync(message, GlobalScope.INSTANCE);
    }

    default Deferred<MessageId> enqueueAsync(Message message, CoroutineScope scope) throws Exception {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return BuildersKt__Builders_commonKt.async$default(scope, null, null, new C26491(message, null), 3, null);
    }

    StateFlow<MessageBusState> getReadinessStateFlow();

    Object requestAndResponse(Message message, Continuation<? super Message> continuation) throws Exception;
}
