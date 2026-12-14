package com.amazon.rabbit.returns.business.revy.adolselection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: ADOLAssignmentConfirming.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0006J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/adolselection/NoOpADOLAssignmentConfirming;", "Lcom/amazon/rabbit/returns/business/revy/adolselection/ADOLAssignmentConfirming;", "<init>", "()V", "refreshItinerary", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getReturnToADOLStopKey", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NoOpADOLAssignmentConfirming implements ADOLAssignmentConfirming {
    public static final NoOpADOLAssignmentConfirming INSTANCE = new NoOpADOLAssignmentConfirming();

    private NoOpADOLAssignmentConfirming() {
    }

    @Override // com.amazon.rabbit.returns.business.revy.adolselection.ADOLAssignmentConfirming
    public /* bridge */ Object awaitItineraryUpdate(Continuation<? super Unit> continuation) {
        return super.awaitItineraryUpdate(continuation);
    }

    @Override // com.amazon.rabbit.returns.business.revy.adolselection.ADOLAssignmentConfirming
    public String getReturnToADOLStopKey() {
        return null;
    }

    @Override // com.amazon.rabbit.returns.business.revy.adolselection.ADOLAssignmentConfirming
    public /* bridge */ boolean hasReturnToADOLActivity() {
        return super.hasReturnToADOLActivity();
    }

    @Override // com.amazon.rabbit.returns.business.revy.adolselection.ADOLAssignmentConfirming
    public /* bridge */ boolean isADOLAlreadyConfirmed() {
        return super.isADOLAlreadyConfirmed();
    }

    @Override // com.amazon.rabbit.returns.business.revy.adolselection.ADOLAssignmentConfirming
    public Object refreshItinerary(Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(true);
    }
}
