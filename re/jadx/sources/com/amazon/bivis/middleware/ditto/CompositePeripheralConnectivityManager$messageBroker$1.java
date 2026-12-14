package com.amazon.bivis.middleware.ditto;

import com.amazon.bivis.middleware.ble.peripheral.PeripheralConnectivityManager;
import com.amazon.bivis.middleware.messaging.BinaryMessage;
import com.amazon.bivis.middleware.messaging.MessageBroker;
import com.amazon.bivis.middleware.utils.Logger;
import com.google.firebase.messaging.MessagingAnalytics$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: CompositePeripheralConnectivityManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0096@¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"com/amazon/bivis/middleware/ditto/CompositePeripheralConnectivityManager$messageBroker$1", "Lcom/amazon/bivis/middleware/messaging/MessageBroker;", "send", "", "message", "Lcom/amazon/bivis/middleware/messaging/BinaryMessage;", "(Lcom/amazon/bivis/middleware/messaging/BinaryMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receive", "Lkotlinx/coroutines/flow/SharedFlow;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CompositePeripheralConnectivityManager$messageBroker$1 implements MessageBroker {
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ CompositePeripheralConnectivityManager this$0;

    public CompositePeripheralConnectivityManager$messageBroker$1(CompositePeripheralConnectivityManager compositePeripheralConnectivityManager, CoroutineScope coroutineScope) {
        this.this$0 = compositePeripheralConnectivityManager;
        this.$coroutineScope = coroutineScope;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.amazon.bivis.middleware.messaging.MessageBroker
    public Object receive(Continuation<? super SharedFlow<BinaryMessage>> continuation) {
        CompositePeripheralConnectivityManager$messageBroker$1$receive$1 compositePeripheralConnectivityManager$messageBroker$1$receive$1;
        Flow[] flowArr;
        int i2;
        Object[] objArr;
        Flow[] flowArr2;
        Object[] objArr2;
        Object objStateIn;
        if (continuation instanceof CompositePeripheralConnectivityManager$messageBroker$1$receive$1) {
            compositePeripheralConnectivityManager$messageBroker$1$receive$1 = (CompositePeripheralConnectivityManager$messageBroker$1$receive$1) continuation;
            int i3 = compositePeripheralConnectivityManager$messageBroker$1$receive$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                compositePeripheralConnectivityManager$messageBroker$1$receive$1.label = i3 - Integer.MIN_VALUE;
            } else {
                compositePeripheralConnectivityManager$messageBroker$1$receive$1 = new CompositePeripheralConnectivityManager$messageBroker$1$receive$1(this, continuation);
            }
        } else {
            compositePeripheralConnectivityManager$messageBroker$1$receive$1 = new CompositePeripheralConnectivityManager$messageBroker$1$receive$1(this, continuation);
        }
        Object objReceive = compositePeripheralConnectivityManager$messageBroker$1$receive$1.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = compositePeripheralConnectivityManager$messageBroker$1$receive$1.label;
        int i5 = 1;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objReceive);
            flowArr = new Flow[2];
            MessageBroker messageBroker = this.this$0.dittoPeripheralConnectivityManager.getMessageBroker();
            compositePeripheralConnectivityManager$messageBroker$1$receive$1.L$0 = flowArr;
            compositePeripheralConnectivityManager$messageBroker$1$receive$1.L$1 = flowArr;
            i2 = 0;
            compositePeripheralConnectivityManager$messageBroker$1$receive$1.I$0 = 0;
            compositePeripheralConnectivityManager$messageBroker$1$receive$1.label = 1;
            objReceive = messageBroker.receive(compositePeripheralConnectivityManager$messageBroker$1$receive$1);
            if (objReceive != coroutine_suspended) {
                objArr = flowArr;
            }
            return coroutine_suspended;
        }
        if (i4 == 1) {
            i2 = compositePeripheralConnectivityManager$messageBroker$1$receive$1.I$0;
            Object[] objArr3 = (Flow[]) compositePeripheralConnectivityManager$messageBroker$1$receive$1.L$1;
            Flow[] flowArr3 = (Flow[]) compositePeripheralConnectivityManager$messageBroker$1$receive$1.L$0;
            ResultKt.throwOnFailure(objReceive);
            objArr = objArr3;
            flowArr = flowArr3;
        } else {
            if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objReceive);
                return objReceive;
            }
            i5 = compositePeripheralConnectivityManager$messageBroker$1$receive$1.I$0;
            Object[] objArr4 = (Flow[]) compositePeripheralConnectivityManager$messageBroker$1$receive$1.L$1;
            Flow[] flowArr4 = (Flow[]) compositePeripheralConnectivityManager$messageBroker$1$receive$1.L$0;
            ResultKt.throwOnFailure(objReceive);
            objArr2 = objArr4;
            flowArr2 = flowArr4;
        }
        objArr2[i5] = objReceive;
        Flow flowMerge = FlowKt.merge(flowArr2);
        CoroutineScope coroutineScope = this.$coroutineScope;
        compositePeripheralConnectivityManager$messageBroker$1$receive$1.L$0 = null;
        compositePeripheralConnectivityManager$messageBroker$1$receive$1.L$1 = null;
        compositePeripheralConnectivityManager$messageBroker$1$receive$1.label = 3;
        objStateIn = FlowKt.stateIn(flowMerge, coroutineScope, compositePeripheralConnectivityManager$messageBroker$1$receive$1);
        if (objStateIn != coroutine_suspended) {
            return coroutine_suspended;
        }
        return objStateIn;
        objArr[i2] = objReceive;
        MessageBroker messageBroker2 = this.this$0.peripheralConnectivityManager.getMessageBroker();
        compositePeripheralConnectivityManager$messageBroker$1$receive$1.L$0 = flowArr;
        compositePeripheralConnectivityManager$messageBroker$1$receive$1.L$1 = flowArr;
        compositePeripheralConnectivityManager$messageBroker$1$receive$1.I$0 = 1;
        compositePeripheralConnectivityManager$messageBroker$1$receive$1.label = 2;
        objReceive = messageBroker2.receive(compositePeripheralConnectivityManager$messageBroker$1$receive$1);
        if (objReceive != coroutine_suspended) {
            Flow[] flowArr5 = flowArr;
            flowArr2 = flowArr5;
            objArr2 = flowArr5;
            objArr2[i5] = objReceive;
            Flow flowMerge2 = FlowKt.merge(flowArr2);
            CoroutineScope coroutineScope2 = this.$coroutineScope;
            compositePeripheralConnectivityManager$messageBroker$1$receive$1.L$0 = null;
            compositePeripheralConnectivityManager$messageBroker$1$receive$1.L$1 = null;
            compositePeripheralConnectivityManager$messageBroker$1$receive$1.label = 3;
            objStateIn = FlowKt.stateIn(flowMerge2, coroutineScope2, compositePeripheralConnectivityManager$messageBroker$1$receive$1);
            if (objStateIn != coroutine_suspended) {
                return objStateIn;
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.amazon.bivis.middleware.messaging.MessageBroker
    public Object send(BinaryMessage binaryMessage, Continuation<? super Unit> continuation) {
        CompositePeripheralConnectivityManager$messageBroker$1$send$1 compositePeripheralConnectivityManager$messageBroker$1$send$1;
        MessageBroker messageBroker;
        if (continuation instanceof CompositePeripheralConnectivityManager$messageBroker$1$send$1) {
            compositePeripheralConnectivityManager$messageBroker$1$send$1 = (CompositePeripheralConnectivityManager$messageBroker$1$send$1) continuation;
            int i2 = compositePeripheralConnectivityManager$messageBroker$1$send$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                compositePeripheralConnectivityManager$messageBroker$1$send$1.label = i2 - Integer.MIN_VALUE;
            } else {
                compositePeripheralConnectivityManager$messageBroker$1$send$1 = new CompositePeripheralConnectivityManager$messageBroker$1$send$1(this, continuation);
            }
        } else {
            compositePeripheralConnectivityManager$messageBroker$1$send$1 = new CompositePeripheralConnectivityManager$messageBroker$1$send$1(this, continuation);
        }
        Object obj = compositePeripheralConnectivityManager$messageBroker$1$send$1.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = compositePeripheralConnectivityManager$messageBroker$1$send$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            PeripheralConnectivityManager value = this.this$0.getActiveManagerFlow$BivisAndroidMiddleware_release().getValue();
            if (value == null || (messageBroker = value.getMessageBroker()) == null) {
                Logger logger = Logger.INSTANCE;
                MessagingAnalytics$$ExternalSyntheticLambda0.m("lookupClass(...)", logger, "MessageBroker not available. Can not send message.", logger.getTAG());
            } else {
                compositePeripheralConnectivityManager$messageBroker$1$send$1.L$0 = SpillingKt.nullOutSpilledVariable(binaryMessage);
                compositePeripheralConnectivityManager$messageBroker$1$send$1.label = 1;
                if (messageBroker.send(binaryMessage, compositePeripheralConnectivityManager$messageBroker$1$send$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
