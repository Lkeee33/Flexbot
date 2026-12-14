package com.amazon.rabbit.android.lasthundredyards.notes.ui;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafetyAlertNoteMetricHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fJ\r\u0010\r\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/notes/ui/SafetyAlertNoteMetricHelper;", "", "hostScreenTag", "", "substopKey", "addressId", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "recordSafetyAlertLinkClickMetric", "", "recordSafetyAlertLinkClickMetric$LastHundredYardsAndroid_release", "recordSafetyAlertDisplayMetric", "recordSafetyAlertDisplayMetric$LastHundredYardsAndroid_release", "Companion", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SafetyAlertNoteMetricHelper {
    private static final String NOTES_DOG_SAFETY_ALERT_DISPLAY = "notes_dog_safety_alert_display";
    private static final String NOTES_DOG_SAFETY_ALERT_LINK = "notes_dog_safety_alert_link";
    private final String addressId;
    private final String hostScreenTag;
    private final MobileAnalyticsHelper mobileAnalyticsHelper;
    private final String substopKey;

    public SafetyAlertNoteMetricHelper(String hostScreenTag, String substopKey, String str, MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(hostScreenTag, "hostScreenTag");
        Intrinsics.checkNotNullParameter(substopKey, "substopKey");
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.hostScreenTag = hostScreenTag;
        this.substopKey = substopKey;
        this.addressId = str;
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    public final void recordSafetyAlertDisplayMetric$LastHundredYardsAndroid_release() {
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_RENDERED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, NOTES_DOG_SAFETY_ALERT_DISPLAY);
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, this.hostScreenTag);
        rabbitMetric.addAttribute(EventAttributes.SUBSTOP_KEY, this.substopKey);
        String str = this.addressId;
        if (str != null) {
            rabbitMetric.addAttribute(EventAttributes.ADDRESS_ID, str);
        }
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }

    public final void recordSafetyAlertLinkClickMetric$LastHundredYardsAndroid_release() {
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_TAPPED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, NOTES_DOG_SAFETY_ALERT_LINK);
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, this.hostScreenTag);
        rabbitMetric.addAttribute(EventAttributes.SUBSTOP_KEY, this.substopKey);
        String str = this.addressId;
        if (str != null) {
            rabbitMetric.addAttribute(EventAttributes.ADDRESS_ID, str);
        }
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }
}
