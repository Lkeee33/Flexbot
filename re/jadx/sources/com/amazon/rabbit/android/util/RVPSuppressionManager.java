package com.amazon.rabbit.android.util;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.data.returns.TransportRequestExtensionsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RVPSuppressionManager.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/util/RVPSuppressionManager;", "", "rvpGatingManager", "Lcom/amazon/rabbit/android/util/RVPGatingManager;", "<init>", "(Lcom/amazon/rabbit/android/util/RVPGatingManager;)V", "shouldShowRVPSuppressedMessage", "", "transportRequests", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RVPSuppressionManager {
    public static final int $stable = 8;
    private final RVPGatingManager rvpGatingManager;

    @Inject
    public RVPSuppressionManager(RVPGatingManager rvpGatingManager) {
        Intrinsics.checkNotNullParameter(rvpGatingManager, "rvpGatingManager");
        this.rvpGatingManager = rvpGatingManager;
    }

    public final boolean shouldShowRVPSuppressedMessage(List<TransportRequest> transportRequests) {
        return this.rvpGatingManager.isRVPSuppressedTagEnabled() && transportRequests != null && TransportRequestExtensionsKt.hasCReturnTRsWithAllVerificationsSuppressed(transportRequests);
    }
}
