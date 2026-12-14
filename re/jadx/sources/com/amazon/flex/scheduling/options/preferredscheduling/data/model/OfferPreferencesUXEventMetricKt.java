package com.amazon.flex.scheduling.options.preferredscheduling.data.model;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfferPreferencesUXEventMetric.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¨\u0006\u0005"}, d2 = {"getRabbitMetric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "Lcom/amazon/flex/scheduling/options/preferredscheduling/data/model/OfferPreferencesUXEventMetric;", "actionTypeAttribute", "", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class OfferPreferencesUXEventMetricKt {

    /* JADX INFO: compiled from: OfferPreferencesUXEventMetric.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OfferPreferencesUXEventMetric.values().length];
            try {
                iArr[OfferPreferencesUXEventMetric.STATION_ATTRIBUTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OfferPreferencesUXEventMetric.DAY_AND_TIME_ATTRIBUTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final RabbitMetric getRabbitMetric(OfferPreferencesUXEventMetric offerPreferencesUXEventMetric, String str) {
        Intrinsics.checkNotNullParameter(offerPreferencesUXEventMetric, "<this>");
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_TAPPED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, OfferPreferencesUXEventMetric.FEATURE_ATTRIBUTE);
        int i2 = WhenMappings.$EnumSwitchMapping$0[offerPreferencesUXEventMetric.ordinal()];
        if (i2 != 1 && i2 != 2) {
            rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, offerPreferencesUXEventMetric.getAttribute());
            return rabbitMetric;
        }
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, offerPreferencesUXEventMetric.getAttribute());
        rabbitMetric.addAttribute(EventAttributes.ACTION_TYPE, str);
        return rabbitMetric;
    }
}
