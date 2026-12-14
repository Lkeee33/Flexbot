package com.amazon.safeguard.enforcement.config;

import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: SafeguardConfigManager.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/enforcement/config/SafeguardConfigManager;", "", "refreshConfig", "", "config", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/safeguard/enforcement/config/SafeguardConfig;", "getConfig", "()Lkotlinx/coroutines/flow/StateFlow;", "safeguard-config-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SafeguardConfigManager {
    StateFlow<SafeguardConfig> getConfig();

    void refreshConfig();
}
