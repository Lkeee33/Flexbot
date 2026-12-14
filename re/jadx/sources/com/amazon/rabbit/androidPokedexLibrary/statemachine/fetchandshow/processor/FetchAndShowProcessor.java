package com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow.processor;

import com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow.ContentContract;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow.FetchAndShowContract;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow.LearningObjectUpdateListener;
import com.amazon.rabbit.brics.ViewRouter;
import com.amazon.rabbit.lapin.messagebus.MessageBusUtilsKt;
import com.amazon.rabbit.platform.messagebus.MessageBusQueueService;
import com.amazon.rabbit.platform.tasks.TaskListener;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: FetchAndShowProcessor.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J0\u0010\u000e\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H&J\u001e\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u0018R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/processor/FetchAndShowProcessor;", "", "requestTopic", "", "getRequestTopic", "()Ljava/lang/String;", "receiveTopic", "getReceiveTopic", "extractContentContract", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/ContentContract;", "content", "Lcom/google/gson/JsonElement;", "contract", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/FetchAndShowContract;", "createViewRouter", "Lcom/amazon/rabbit/brics/ViewRouter;", "contentContract", "taskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "learningObjectUpdateListener", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/LearningObjectUpdateListener;", "fetchLearningObject", "messageBus", "Lcom/amazon/rabbit/platform/messagebus/MessageBusQueueService;", "(Lcom/amazon/rabbit/platform/messagebus/MessageBusQueueService;Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/FetchAndShowContract;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FetchAndShowProcessor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: FetchAndShowProcessor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/processor/FetchAndShowProcessor$Companion;", "", "<init>", "()V", "MESSAGE_BUS_TIMEOUT", "Lkotlin/time/Duration;", "J", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final long MESSAGE_BUS_TIMEOUT;

        static {
            Duration.Companion companion = Duration.Companion;
            MESSAGE_BUS_TIMEOUT = DurationKt.toDuration(10, DurationUnit.SECONDS);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: FetchAndShowProcessor.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Object fetchLearningObject(FetchAndShowProcessor fetchAndShowProcessor, MessageBusQueueService messageBusQueueService, FetchAndShowContract fetchAndShowContract, Continuation<? super JsonElement> continuation) {
            return FetchAndShowProcessor.super.fetchLearningObject(messageBusQueueService, fetchAndShowContract, continuation);
        }
    }

    /* JADX INFO: renamed from: com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow.processor.FetchAndShowProcessor$fetchLearningObject$1, reason: invalid class name */
    /* JADX INFO: compiled from: FetchAndShowProcessor.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow.processor.FetchAndShowProcessor", f = "FetchAndShowProcessor.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {37, 63}, m = "fetchLearningObject$suspendImpl", n = {"$this", "messageBus", "contract", "$this", "messageBus", "contract", "$this$requestReceive_u2dx2RqbK4_u24default$iv", "requestTopic$iv", "requestPayload$iv", "receiveTopic$iv", "gson$iv", "timeout$iv", "$i$f$requestReceive-x2RqbK4"}, nl = {39, 66}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0", "I$0"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FetchAndShowProcessor.fetchLearningObject$suspendImpl(FetchAndShowProcessor.this, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    static /* synthetic */ Object fetchLearningObject$suspendImpl(FetchAndShowProcessor fetchAndShowProcessor, MessageBusQueueService messageBusQueueService, FetchAndShowContract fetchAndShowContract, Continuation<? super JsonElement> continuation) {
        AnonymousClass1 anonymousClass1;
        FetchAndShowContract fetchAndShowContract2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = fetchAndShowProcessor.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = fetchAndShowProcessor.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            String receiveTopic = fetchAndShowProcessor.getReceiveTopic();
            anonymousClass1.L$0 = fetchAndShowProcessor;
            anonymousClass1.L$1 = messageBusQueueService;
            fetchAndShowContract2 = fetchAndShowContract;
            anonymousClass1.L$2 = fetchAndShowContract2;
            anonymousClass1.label = 1;
            if (MessageBusUtilsKt.consumeOldMessages(messageBusQueueService, receiveTopic, anonymousClass1) != coroutine_suspended) {
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        FetchAndShowContract fetchAndShowContract3 = (FetchAndShowContract) anonymousClass1.L$2;
        messageBusQueueService = (MessageBusQueueService) anonymousClass1.L$1;
        FetchAndShowProcessor fetchAndShowProcessor2 = (FetchAndShowProcessor) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        fetchAndShowContract2 = fetchAndShowContract3;
        fetchAndShowProcessor = fetchAndShowProcessor2;
        MessageBusQueueService messageBusQueueService2 = messageBusQueueService;
        String requestTopic = fetchAndShowProcessor.getRequestTopic();
        JsonElement messageContent = fetchAndShowContract2.getRequestInfo().getMessageContent();
        String receiveTopic2 = fetchAndShowProcessor.getReceiveTopic();
        long j2 = Companion.MESSAGE_BUS_TIMEOUT;
        Gson default_gson = MessageBusUtilsKt.getDEFAULT_GSON();
        FetchAndShowProcessor$fetchLearningObject$suspendImpl$$inlined$requestReceivex2RqbK4$default$1 fetchAndShowProcessor$fetchLearningObject$suspendImpl$$inlined$requestReceivex2RqbK4$default$1 = new FetchAndShowProcessor$fetchLearningObject$suspendImpl$$inlined$requestReceivex2RqbK4$default$1(messageBusQueueService2, requestTopic, messageContent, receiveTopic2, default_gson, null);
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(fetchAndShowProcessor);
        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(messageBusQueueService2);
        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(fetchAndShowContract2);
        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(messageBusQueueService2);
        anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(requestTopic);
        anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(messageContent);
        anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(receiveTopic2);
        anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(default_gson);
        anonymousClass1.J$0 = j2;
        anonymousClass1.I$0 = 0;
        anonymousClass1.label = 2;
        Object objM22884withTimeoutKLykuaI = TimeoutKt.m22884withTimeoutKLykuaI(j2, fetchAndShowProcessor$fetchLearningObject$suspendImpl$$inlined$requestReceivex2RqbK4$default$1, anonymousClass1);
        return objM22884withTimeoutKLykuaI == coroutine_suspended ? coroutine_suspended : objM22884withTimeoutKLykuaI;
    }

    ViewRouter<?, ?> createViewRouter(FetchAndShowContract contract, ContentContract contentContract, TaskListener taskListener, LearningObjectUpdateListener learningObjectUpdateListener);

    ContentContract extractContentContract(JsonElement content, FetchAndShowContract contract);

    default Object fetchLearningObject(MessageBusQueueService messageBusQueueService, FetchAndShowContract fetchAndShowContract, Continuation<? super JsonElement> continuation) {
        return fetchLearningObject$suspendImpl(this, messageBusQueueService, fetchAndShowContract, continuation);
    }

    String getReceiveTopic();

    String getRequestTopic();
}
