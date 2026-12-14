package com.amazon.rabbit.android.presentation.stops.delegate;

import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;

/* JADX INFO: compiled from: StopArrivalNavigator.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/stops/delegate/StopArrivalNavigator;", "", "getStopArrivalIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "stopId", "", "isRetry", "", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StopArrivalNavigator {
    Intent getStopArrivalIntent(Context context, String stopId, boolean isRetry);
}
