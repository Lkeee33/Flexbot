package com.iloq.lock.communication.sdk.api.data;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes15.dex */
public interface KeyDataProvider {
    static /* synthetic */ Object getBlockListProgrammingTasks$default(KeyDataProvider keyDataProvider, String str, int i2, int i3, int i4, Continuation continuation, int i5, Object obj) {
        if (obj == null) {
            return keyDataProvider.getBlockListProgrammingTasks(str, i2, i3, continuation);
        }
        throw new UnsupportedOperationException();
    }

    Object getBlockListProgrammingTasks(String str, int i2, int i3, Continuation continuation);

    Object getClientCMACSecret(String str, ContinuationImpl continuationImpl);

    Object getClientDeriveSecret(String str, ContinuationImpl continuationImpl);

    Object getIdList(ContinuationImpl continuationImpl);

    LocationResult getLocationResult();

    Object getLockProgrammingTask(String str, String str2, ContinuationImpl continuationImpl);

    Object getLogReadProgrammingTask(String str, ContinuationImpl continuationImpl);

    String getMobileClientId();

    Object getTrustedTime(ContinuationImpl continuationImpl);

    Object isKeyProgrammingPacketValid();

    Boolean isLockOpenConfirmationRequired();

    Object isTimeDiffOk(String str, ContinuationImpl continuationImpl);

    Object onKeyIdIdentified(int i2, String str, String str2, ContinuationImpl continuationImpl);

    Unit onKeyIdNotFoundInPrimaryList();

    void onLockProgrammingStarted(String str, String str2);

    Object onSingleLog(String str, String str2, LogType logType, String str3, LocationResult locationResult, Continuation<? super Unit> continuation);

    Object shouldFetchAuditTrail(String str, String str2, ContinuationImpl continuationImpl);
}
