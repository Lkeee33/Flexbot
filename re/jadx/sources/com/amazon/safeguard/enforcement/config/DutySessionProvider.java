package com.amazon.safeguard.enforcement.config;

import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: DutySessionProvider.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/enforcement/config/DutySessionProvider;", "", "sessionIdState", "Lkotlinx/coroutines/flow/StateFlow;", "", "getSessionIdState", "()Lkotlinx/coroutines/flow/StateFlow;", "safeguard-config-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DutySessionProvider {
    StateFlow<String> getSessionIdState();
}
