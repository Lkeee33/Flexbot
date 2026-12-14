package com.amazon.rabbit.android.lasthundredyards.notes.ui;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageNoteDetailsMetricHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000bJ\r\u0010\f\u001a\u00020\nH\u0000¢\u0006\u0002\b\rJ\r\u0010\u000e\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/notes/ui/PackageNoteDetailsMetricHelper;", "", "hostScreenTag", "", "substopKey", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "recordDropPointNotesToggle", "", "recordDropPointNotesToggle$LastHundredYardsAndroid_release", "recordOneClickAccessLinkClickMetric", "recordOneClickAccessLinkClickMetric$LastHundredYardsAndroid_release", "recordAccessibilityInstructionsMetric", "recordAccessibilityInstructionsMetric$LastHundredYardsAndroid_release", "recordSubstopRequirementRenderedMetric", "uiElement", "recordSubstopRequirementRenderedMetric$LastHundredYardsAndroid_release", "Companion", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PackageNoteDetailsMetricHelper {
    private static final String NOTES_ONE_CLICK_ACCESS_LINK = "notes_one_click_access_link";
    private static final String TOGGLE_DROPPOINT = "toggle_droppoint";
    private static final String UNSTRUCTURED_NOTE_ACCESSIBILITY_INSTRUCTIONS = "accessibility_instructions_notes";
    private final String hostScreenTag;
    private final MobileAnalyticsHelper mobileAnalyticsHelper;
    private final String substopKey;

    public PackageNoteDetailsMetricHelper(String hostScreenTag, String substopKey, MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(hostScreenTag, "hostScreenTag");
        Intrinsics.checkNotNullParameter(substopKey, "substopKey");
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.hostScreenTag = hostScreenTag;
        this.substopKey = substopKey;
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    public final void recordAccessibilityInstructionsMetric$LastHundredYardsAndroid_release() {
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_RENDERED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, UNSTRUCTURED_NOTE_ACCESSIBILITY_INSTRUCTIONS);
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, this.hostScreenTag);
        rabbitMetric.addAttribute(EventAttributes.SUBSTOP_KEY, this.substopKey);
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }

    public final void recordDropPointNotesToggle$LastHundredYardsAndroid_release() {
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_TAPPED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, TOGGLE_DROPPOINT);
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, this.hostScreenTag);
        rabbitMetric.addAttribute(EventAttributes.SUBSTOP_KEY, this.substopKey);
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }

    public final void recordOneClickAccessLinkClickMetric$LastHundredYardsAndroid_release() {
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_TAPPED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, NOTES_ONE_CLICK_ACCESS_LINK);
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, this.hostScreenTag);
        rabbitMetric.addAttribute(EventAttributes.SUBSTOP_KEY, this.substopKey);
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }

    public final void recordSubstopRequirementRenderedMetric$LastHundredYardsAndroid_release(String uiElement) {
        Intrinsics.checkNotNullParameter(uiElement, "uiElement");
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_RENDERED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, uiElement);
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, this.hostScreenTag);
        rabbitMetric.addAttribute(EventAttributes.SUBSTOP_KEY, this.substopKey);
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }
}
