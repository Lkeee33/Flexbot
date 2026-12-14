package com.iloq.lock.communication.sdk.a.e.b;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: loaded from: classes15.dex */
public interface openLock {
    Object e1(byte[] bArr, ContinuationImpl continuationImpl);

    Object getNfcDeviceType(SuspendLambda suspendLambda);

    Object openLock(ContinuationImpl continuationImpl);

    Object openLock(byte[] bArr, Continuation<? super Unit> continuation);

    Object readNfcDeviceInfo(SuspendLambda suspendLambda);

    SharedFlow readNfcDeviceInfo();
}
