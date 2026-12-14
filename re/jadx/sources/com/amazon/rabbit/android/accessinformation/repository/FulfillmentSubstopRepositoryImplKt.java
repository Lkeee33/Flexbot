package com.amazon.rabbit.android.accessinformation.repository;

import kotlin.Metadata;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: FulfillmentSubstopRepositoryImpl.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0002"}, d2 = {"stateMachineExecutionMutex", "Lkotlinx/coroutines/sync/Mutex;", "RabbitAndroidAccessInformation_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FulfillmentSubstopRepositoryImplKt {
    private static final Mutex stateMachineExecutionMutex = MutexKt.Mutex$default(false, 1, null);
}
