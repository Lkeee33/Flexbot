package com.amazon.rabbit.android.presentation.itinerary;

import android.app.Activity;
import android.app.Application;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.onroad.core.stops.Stops;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: BridgeToWorkManager.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/BridgeToWorkManager;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "onBridgeToWorkClicked", "", "activity", "Landroid/app/Activity;", "default", "Lkotlin/Function0;", "onActivityResumedObserved", "getVisibility", "", MagicStopsDaoConstants.TABLE_STOPS, "Lcom/amazon/rabbit/android/onroad/core/stops/Stops;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BridgeToWorkManager extends Application.ActivityLifecycleCallbacks {
    int getVisibility(Stops stops);

    void onActivityResumedObserved(Activity activity);

    void onBridgeToWorkClicked(Activity activity, Function0<Unit> function0);
}
