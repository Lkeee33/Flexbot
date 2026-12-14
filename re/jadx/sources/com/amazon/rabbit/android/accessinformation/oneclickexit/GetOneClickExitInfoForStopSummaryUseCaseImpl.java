package com.amazon.rabbit.android.accessinformation.oneclickexit;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.itinerary.models.bundles.StopBundle;
import com.amazon.rabbit.android.accessinformation.api.oneclickexit.AccessOneClickExitTimerStore;
import com.amazon.rabbit.android.accessinformation.api.oneclickexit.GetOneClickExitInfoForStopSummaryUseCase;
import com.amazon.rabbit.android.accessinformation.helper.FulfillmentExtensionsKt;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetOneClickExitInfoForStopSummaryUseCaseImpl.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u00060\tj\u0002`\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/oneclickexit/GetOneClickExitInfoForStopSummaryUseCaseImpl;", "Lcom/amazon/rabbit/android/accessinformation/api/oneclickexit/GetOneClickExitInfoForStopSummaryUseCase;", "accessOneClickExitTimerStore", "Lcom/amazon/rabbit/android/accessinformation/api/oneclickexit/AccessOneClickExitTimerStore;", "<init>", "(Lcom/amazon/rabbit/android/accessinformation/api/oneclickexit/AccessOneClickExitTimerStore;)V", "invoke", "Lcom/amazon/rabbit/android/accessinformation/api/oneclickexit/GetOneClickExitInfoForStopSummaryUseCase$OneClickExitInfo;", "stopBundle", "Lcom/amazon/lastmile/itinerary/models/bundles/StopBundle;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/StopBundle;", "isOneClickExitSupportedForStop", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GetOneClickExitInfoForStopSummaryUseCaseImpl implements GetOneClickExitInfoForStopSummaryUseCase {
    public static final int $stable = 8;
    private final AccessOneClickExitTimerStore accessOneClickExitTimerStore;

    @Inject
    public GetOneClickExitInfoForStopSummaryUseCaseImpl(AccessOneClickExitTimerStore accessOneClickExitTimerStore) {
        Intrinsics.checkNotNullParameter(accessOneClickExitTimerStore, "accessOneClickExitTimerStore");
        this.accessOneClickExitTimerStore = accessOneClickExitTimerStore;
    }

    @Override // com.amazon.rabbit.android.accessinformation.api.oneclickexit.GetOneClickExitInfoForStopSummaryUseCase
    public GetOneClickExitInfoForStopSummaryUseCase.OneClickExitInfo invoke(StopBundle stopBundle, boolean isOneClickExitSupportedForStop) {
        Intrinsics.checkNotNullParameter(stopBundle, "stopBundle");
        Set<String> scannableIds = FulfillmentExtensionsKt.getScannableIds(stopBundle);
        return new GetOneClickExitInfoForStopSummaryUseCase.OneClickExitInfo(isOneClickExitSupportedForStop && this.accessOneClickExitTimerStore.timerExists(scannableIds), this.accessOneClickExitTimerStore.isExpired(scannableIds));
    }
}
