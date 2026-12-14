package com.amazon.rabbit.android.app.platform.demo;

import com.amazon.mobile.attestation.AttestationMetricValue;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: Counter.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0007\u001a\u00020\bH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/app/platform/demo/Counter;", "", "count", "Lkotlinx/coroutines/flow/StateFlow;", "", "getCount", "()Lkotlinx/coroutines/flow/StateFlow;", AttestationMetricValue.FLOW_RESET, "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Counter {
    StateFlow<Integer> getCount();

    void reset();
}
