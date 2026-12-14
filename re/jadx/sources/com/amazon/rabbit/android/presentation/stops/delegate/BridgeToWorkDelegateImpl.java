package com.amazon.rabbit.android.presentation.stops.delegate;

import android.app.Activity;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.onroad.core.stops.Stops;
import com.amazon.rabbit.android.presentation.itinerary.BridgeToWorkManager;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BridgeToWorkDelegateImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/presentation/stops/delegate/BridgeToWorkDelegateImpl;", "Lcom/amazon/rabbit/android/presentation/stops/delegate/BridgeToWorkDelegate;", "manager", "Lcom/amazon/rabbit/android/presentation/itinerary/BridgeToWorkManager;", "<init>", "(Lcom/amazon/rabbit/android/presentation/itinerary/BridgeToWorkManager;)V", "getVisibility", "", MagicStopsDaoConstants.TABLE_STOPS, "Lcom/amazon/rabbit/android/onroad/core/stops/Stops;", "onBridgeToWorkClicked", "", "activity", "Landroid/app/Activity;", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lkotlin/Function0;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BridgeToWorkDelegateImpl implements BridgeToWorkDelegate {
    public static final int $stable = 8;
    private final BridgeToWorkManager manager;

    @Inject
    public BridgeToWorkDelegateImpl(BridgeToWorkManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.manager = manager;
    }

    @Override // com.amazon.rabbit.android.presentation.stops.delegate.BridgeToWorkDelegate
    public int getVisibility(Stops stops) {
        Intrinsics.checkNotNullParameter(stops, "stops");
        return this.manager.getVisibility(stops);
    }

    @Override // com.amazon.rabbit.android.presentation.stops.delegate.BridgeToWorkDelegate
    public void onBridgeToWorkClicked(Activity activity, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.manager.onBridgeToWorkClicked(activity, callback);
    }
}
