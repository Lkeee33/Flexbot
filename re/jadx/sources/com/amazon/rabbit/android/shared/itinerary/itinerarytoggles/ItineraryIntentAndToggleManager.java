package com.amazon.rabbit.android.shared.itinerary.itinerarytoggles;

import android.content.Context;
import android.content.Intent;
import com.amazon.rabbit.android.shared.itinerary.view.ToggleInitializationMode;
import kotlin.Metadata;

/* JADX INFO: compiled from: ItineraryIntentAndToggleManager.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nJ\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/shared/itinerary/itinerarytoggles/ItineraryIntentAndToggleManager;", "", "getItineraryIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "selectedTogglePosition", "", "getInitializationMode", "Lcom/amazon/rabbit/android/shared/itinerary/view/ToggleInitializationMode;", "Companion", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ItineraryIntentAndToggleManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String EXTRA_SELECTED_ITINERARY_TOGGLE_POSITION = "selectedItineraryTogglePosition";

    /* JADX INFO: compiled from: ItineraryIntentAndToggleManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/shared/itinerary/itinerarytoggles/ItineraryIntentAndToggleManager$Companion;", "", "<init>", "()V", "EXTRA_SELECTED_ITINERARY_TOGGLE_POSITION", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String EXTRA_SELECTED_ITINERARY_TOGGLE_POSITION = "selectedItineraryTogglePosition";

        private Companion() {
        }
    }

    ToggleInitializationMode getInitializationMode(Context context);

    Intent getItineraryIntent(Context context, int selectedTogglePosition);
}
