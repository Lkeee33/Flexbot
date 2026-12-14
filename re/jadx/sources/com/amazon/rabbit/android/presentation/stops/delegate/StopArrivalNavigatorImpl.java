package com.amazon.rabbit.android.presentation.stops.delegate;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.presentation.stops.StopArrivalActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopArrivalNavigatorImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/stops/delegate/StopArrivalNavigatorImpl;", "Lcom/amazon/rabbit/android/presentation/stops/delegate/StopArrivalNavigator;", "<init>", "()V", "getStopArrivalIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "stopId", "", "isRetry", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StopArrivalNavigatorImpl implements StopArrivalNavigator {
    public static final int $stable = 0;

    @Inject
    public StopArrivalNavigatorImpl() {
    }

    @Override // com.amazon.rabbit.android.presentation.stops.delegate.StopArrivalNavigator
    public Intent getStopArrivalIntent(Context context, String stopId, boolean isRetry) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intent stopArrivalIntent = StopArrivalActivity.getStopArrivalIntent(context, stopId, isRetry);
        Intrinsics.checkNotNullExpressionValue(stopArrivalIntent, "getStopArrivalIntent(...)");
        return stopArrivalIntent;
    }
}
