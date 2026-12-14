package com.amazon.rabbit.android.presentation.pickup.loadingguidance;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.deg.ItinerarySyncManager;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import io.ktor.utils.io.charsets.UTFKt$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParallelLoadingItineraryRefreshBroadcastReceiver.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0002\u0014\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\u001c\u0010\u000f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/ParallelLoadingItineraryRefreshBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "itinerarySyncManager", "Lcom/amazon/rabbit/android/data/deg/ItinerarySyncManager;", "getItinerarySyncManager", "()Lcom/amazon/rabbit/android/data/deg/ItinerarySyncManager;", "setItinerarySyncManager", "(Lcom/amazon/rabbit/android/data/deg/ItinerarySyncManager;)V", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/ParallelLoadingItineraryRefreshBroadcastReceiver$Callback;", "setCallback", "", "removeCallback", "onReceive", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "Callback", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Singleton
public final class ParallelLoadingItineraryRefreshBroadcastReceiver extends BroadcastReceiver {
    private Callback callback;

    @Inject
    public ItinerarySyncManager itinerarySyncManager;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ParallelLoadingItineraryRefreshBroadcastReceiver.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/ParallelLoadingItineraryRefreshBroadcastReceiver$Callback;", "", "itineraryRefreshed", "", "isSuccessful", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Callback {
        void itineraryRefreshed(boolean isSuccessful);
    }

    /* JADX INFO: compiled from: ParallelLoadingItineraryRefreshBroadcastReceiver.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/ParallelLoadingItineraryRefreshBroadcastReceiver$Companion;", "", "<init>", "()V", "getIntentFilter", "Landroid/content/IntentFilter;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final IntentFilter getIntentFilter() {
            return new IntentFilter(ItinerarySyncManager.INTENT_ACTION_ITINERARY_UPDATED);
        }
    }

    public final ItinerarySyncManager getItinerarySyncManager() {
        ItinerarySyncManager itinerarySyncManager = this.itinerarySyncManager;
        if (itinerarySyncManager != null) {
            return itinerarySyncManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itinerarySyncManager");
        return null;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        UTFKt$$ExternalSyntheticOutline0.m("[LoadingGuidance] Received broadcast: ", intent != null ? intent.getAction() : null, "ParallelLoadingItineraryRefreshBroadcastReceiver", (Throwable) null);
        if (intent != null) {
            String action = intent.getAction();
            if (action == null || action.hashCode() != 136358128 || !action.equals(ItinerarySyncManager.INTENT_ACTION_ITINERARY_UPDATED)) {
                UTFKt$$ExternalSyntheticOutline0.m("[LoadingGuidance] Ignoring broadcast: ", intent.getAction(), "ParallelLoadingItineraryRefreshBroadcastReceiver", (Throwable) null);
                return;
            }
            RLog.i("ParallelLoadingItineraryRefreshBroadcastReceiver", "[LoadingGuidance] Processing itinerary update", (Throwable) null);
            Callback callback = this.callback;
            if (callback != null) {
                callback.itineraryRefreshed(true);
            } else {
                RLog.i("ParallelLoadingItineraryRefreshBroadcastReceiver", "[LoadingGuidance] Callback is null", (Throwable) null);
            }
        }
    }

    public final void removeCallback(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (Intrinsics.areEqual(this.callback, callback)) {
            this.callback = null;
        }
    }

    public final void setCallback(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
    }

    public final void setItinerarySyncManager(ItinerarySyncManager itinerarySyncManager) {
        Intrinsics.checkNotNullParameter(itinerarySyncManager, "<set-?>");
        this.itinerarySyncManager = itinerarySyncManager;
    }
}
