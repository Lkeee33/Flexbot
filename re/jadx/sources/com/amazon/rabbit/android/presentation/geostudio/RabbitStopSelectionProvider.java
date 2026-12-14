package com.amazon.rabbit.android.presentation.geostudio;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.geostudio.sdk.gateway.StopSelectionProvider;
import com.amazon.geostudio.sdk.gateway.StopSelectionSnapshot;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitStopSelectionProvider.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/presentation/geostudio/RabbitStopSelectionProvider;", "Lcom/amazon/geostudio/sdk/gateway/StopSelectionProvider;", "snapshot", "Lcom/amazon/geostudio/sdk/gateway/StopSelectionSnapshot;", "<init>", "(Lcom/amazon/geostudio/sdk/gateway/StopSelectionSnapshot;)V", "stopSelectionSnapshot", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitStopSelectionProvider implements StopSelectionProvider {
    public static final int $stable = 8;
    private final StopSelectionSnapshot snapshot;

    public RabbitStopSelectionProvider(StopSelectionSnapshot snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        this.snapshot = snapshot;
    }

    @Override // com.amazon.geostudio.sdk.gateway.StopSelectionProvider
    /* JADX INFO: renamed from: stopSelectionSnapshot, reason: from getter */
    public StopSelectionSnapshot getSnapshot() {
        return this.snapshot;
    }
}
