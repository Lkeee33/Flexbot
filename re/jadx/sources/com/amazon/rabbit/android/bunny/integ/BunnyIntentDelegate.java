package com.amazon.rabbit.android.bunny.integ;

import com.amazon.rabbit.android.bunny.data.IntentDelegate;
import com.amazon.rabbit.android.data.deg.ItinerarySyncManager;
import com.amazon.rabbit.android.data.sync.broadcast.BroadcastIntentDefinitions;
import kotlin.Metadata;

/* JADX INFO: compiled from: BunnyIntentDelegate.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/bunny/integ/BunnyIntentDelegate;", "Lcom/amazon/rabbit/android/bunny/data/IntentDelegate;", "<init>", "()V", "getDriverSignedOutIntentAction", "", "getDriverOnDutyIntentAction", "getDriverOffDutyIntentAction", "getRabbitTRsDownloadedIntentAction", "getRabbitStopsUpdatedIntentAction", "getRabbitItineraryUpdatedIntentAction", "RabbitBunnyIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BunnyIntentDelegate implements IntentDelegate {
    @Override // com.amazon.rabbit.android.bunny.data.IntentDelegate
    public String getDriverOffDutyIntentAction() {
        return BroadcastIntentDefinitions.INTENT_ACTION_USER_OFF_DUTY;
    }

    @Override // com.amazon.rabbit.android.bunny.data.IntentDelegate
    public String getDriverOnDutyIntentAction() {
        return BroadcastIntentDefinitions.INTENT_ACTION_USER_ON_DUTY;
    }

    @Override // com.amazon.rabbit.android.bunny.data.IntentDelegate
    public String getDriverSignedOutIntentAction() {
        return BroadcastIntentDefinitions.INTENT_ACTION_USER_SIGNED_OUT;
    }

    @Override // com.amazon.rabbit.android.bunny.data.IntentDelegate
    public String getRabbitItineraryUpdatedIntentAction() {
        return ItinerarySyncManager.INTENT_ACTION_ITINERARY_UPDATED;
    }

    @Override // com.amazon.rabbit.android.bunny.data.IntentDelegate
    public String getRabbitStopsUpdatedIntentAction() {
        return BroadcastIntentDefinitions.INTENT_ACTION_STOPS_UPDATED;
    }

    @Override // com.amazon.rabbit.android.bunny.data.IntentDelegate
    public String getRabbitTRsDownloadedIntentAction() {
        return BroadcastIntentDefinitions.INTENT_ACTION_TRS_DOWNLOADED;
    }
}
