package com.amazon.majixplatform.external;

import android.app.Activity;
import kotlin.Metadata;

/* JADX INFO: compiled from: TripSafetyActionHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/majixplatform/external/TripSafetyActionHandler;", "", "emergencyCallPillLabel", "", "isReportIncidentAvailable", "", "onEmergencyCallPillTapped", "", "activity", "Landroid/app/Activity;", "onAmazonHelplinePillTapped", "onReportDogPillTapped", "onReportIncidentPillTapped", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TripSafetyActionHandler {
    String emergencyCallPillLabel();

    boolean isReportIncidentAvailable();

    void onAmazonHelplinePillTapped(Activity activity);

    void onEmergencyCallPillTapped(Activity activity);

    void onReportDogPillTapped(Activity activity);

    void onReportIncidentPillTapped(Activity activity);
}
