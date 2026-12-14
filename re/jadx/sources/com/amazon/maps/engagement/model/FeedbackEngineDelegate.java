package com.amazon.maps.engagement.model;

import android.content.Context;
import android.content.Intent;
import com.amazon.maps.visual.model.ViewportState;
import kotlin.Metadata;

/* JADX INFO: compiled from: FeedbackEngineDelegate.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nJ\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/maps/engagement/model/FeedbackEngineDelegate;", "", "getFeedbackIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "cameraPosition", "Lcom/amazon/maps/visual/model/ViewportState;", "routingEnabled", "", "Companion", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FeedbackEngineDelegate {
    public static final String COMPONENT_NAME = "com.amazon.feedback.client.FeedbackEngine";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String FEEDBACK_SUBMITTED_INDICATOR = "com.amazon.feedback.submitted.indicator";
    public static final String MAPS_DATA_PROVIDER_FLAG = "maps_data_provider";

    /* JADX INFO: compiled from: FeedbackEngineDelegate.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/maps/engagement/model/FeedbackEngineDelegate$Companion;", "", "<init>", "()V", "COMPONENT_NAME", "", "FEEDBACK_SUBMITTED_INDICATOR", "MAPS_DATA_PROVIDER_FLAG", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String COMPONENT_NAME = "com.amazon.feedback.client.FeedbackEngine";
        public static final String FEEDBACK_SUBMITTED_INDICATOR = "com.amazon.feedback.submitted.indicator";
        public static final String MAPS_DATA_PROVIDER_FLAG = "maps_data_provider";

        private Companion() {
        }
    }

    Intent getFeedbackIntent(Context context, ViewportState cameraPosition, boolean routingEnabled);
}
