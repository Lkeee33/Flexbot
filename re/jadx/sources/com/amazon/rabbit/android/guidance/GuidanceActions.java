package com.amazon.rabbit.android.guidance;

import com.amazon.rabbit.geostudio.gateway.IncidentAbandonmentMetric;
import kotlin.Metadata;

/* JADX INFO: compiled from: GuidanceConstants.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/guidance/GuidanceActions;", "", "<init>", "()V", GuidanceActions.VIEW_ALL_DELIVERY_NOTES, "", GuidanceActions.CALL_THE_CUSTOMER, GuidanceActions.REQUEST_CALL_FROM_SUPPORT, "COMPLETED", IncidentAbandonmentMetric.REASON_DISMISSED, "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GuidanceActions {
    public static final String CALL_THE_CUSTOMER = "CALL_THE_CUSTOMER";
    public static final String COMPLETED = "Completed";
    public static final String DISMISSED = "Dismissed";
    public static final GuidanceActions INSTANCE = new GuidanceActions();
    public static final String REQUEST_CALL_FROM_SUPPORT = "REQUEST_CALL_FROM_SUPPORT";
    public static final String VIEW_ALL_DELIVERY_NOTES = "VIEW_ALL_DELIVERY_NOTES";

    private GuidanceActions() {
    }
}
