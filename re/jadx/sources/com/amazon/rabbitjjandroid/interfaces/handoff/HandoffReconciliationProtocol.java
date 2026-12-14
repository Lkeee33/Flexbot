package com.amazon.rabbitjjandroid.interfaces.handoff;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: HandoffReconciliationProtocol.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H&¢\u0006\u0002\u0010\tJ \u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000fR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffReconciliationProtocol;", "", "supportedProtocolVersion", "", "getSupportedProtocolVersion", "()I", "negotiateVersion", "remoteMinVersion", "remoteMaxVersion", "(II)Ljava/lang/Integer;", "reconcile", "Lcom/amazon/rabbitjjandroid/interfaces/handoff/ReconciliationOutcome;", "localCheckpoint", "Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffStateContract;", "remoteCheckpoint", "(Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffStateContract;Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffStateContract;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HandoffReconciliationProtocol {
    int getSupportedProtocolVersion();

    Integer negotiateVersion(int remoteMinVersion, int remoteMaxVersion);

    Object reconcile(HandoffStateContract handoffStateContract, HandoffStateContract handoffStateContract2, Continuation<? super ReconciliationOutcome> continuation);
}
