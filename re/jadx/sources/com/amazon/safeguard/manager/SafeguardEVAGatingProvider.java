package com.amazon.safeguard.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.eva.core.interfaces.EVAGatingProvider;
import com.amazon.safeguard.manager.api.FeatureGatingProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: SafeguardEVAGatingProvider.kt */
/* JADX INFO: loaded from: classes18.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/safeguard/manager/SafeguardEVAGatingProvider;", "Lcom/amazon/eva/core/interfaces/EVAGatingProvider;", "gatingProvider", "Lcom/amazon/safeguard/manager/api/FeatureGatingProvider;", "<init>", "(Lcom/amazon/safeguard/manager/api/FeatureGatingProvider;)V", "isEVAEnabled", "Lkotlinx/coroutines/flow/StateFlow;", "", "()Lkotlinx/coroutines/flow/StateFlow;", "safeguard-manager-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SafeguardEVAGatingProvider implements EVAGatingProvider {
    public static final int $stable = 8;
    private final FeatureGatingProvider gatingProvider;

    public SafeguardEVAGatingProvider(FeatureGatingProvider gatingProvider) {
        Intrinsics.checkNotNullParameter(gatingProvider, "gatingProvider");
        this.gatingProvider = gatingProvider;
    }

    @Override // com.amazon.eva.core.interfaces.EVAGatingProvider
    public StateFlow<Boolean> isEVAEnabled() {
        return this.gatingProvider.isEVAEnabled();
    }
}
