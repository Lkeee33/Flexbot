package com.amazon.lux.api.model.gate;

import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: LuxGateOptionsProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016R\u001e\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lux/api/model/gate/LuxGateOptionsProvider;", "", "gateOptions", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/amazon/lux/api/model/gate/LuxGateOption;", "getGateOptions", "()Lkotlinx/coroutines/flow/StateFlow;", "reloadGateOptions", "", "cleanUp", "LuxAndroidMobileAnalytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LuxGateOptionsProvider {

    /* JADX INFO: compiled from: LuxGateOptionsProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void cleanUp(LuxGateOptionsProvider luxGateOptionsProvider) {
            LuxGateOptionsProvider.super.cleanUp();
        }

        @Deprecated
        public static void reloadGateOptions(LuxGateOptionsProvider luxGateOptionsProvider) {
            LuxGateOptionsProvider.super.reloadGateOptions();
        }
    }

    default void cleanUp() {
    }

    StateFlow<List<LuxGateOption>> getGateOptions();

    default void reloadGateOptions() {
    }
}
