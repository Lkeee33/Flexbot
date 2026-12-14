package com.amazon.rabbit.android.presentation.pickup.unified.synchronizer;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: PickupStateMachineSynchronizer.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bR\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0005¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/unified/synchronizer/PickupStateMachineSynchronizer;", "", "isSynchronized", "Lkotlinx/coroutines/flow/StateFlow;", "", "()Lkotlinx/coroutines/flow/StateFlow;", "synchronize", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PickupStateMachineSynchronizer {
    StateFlow<Boolean> isSynchronized();

    Object synchronize(Continuation<? super Unit> continuation);
}
