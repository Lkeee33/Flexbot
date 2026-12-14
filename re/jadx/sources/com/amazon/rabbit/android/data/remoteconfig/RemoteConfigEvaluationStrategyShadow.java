package com.amazon.rabbit.android.data.remoteconfig;

import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class RemoteConfigEvaluationStrategyShadow implements RemoteConfigEvaluationStrategy {
    private static final String ACTUAL = "ACTUAL";
    private static final String LOG_TAG = "RemoteConfigEvaluationStrategyShadow";
    private static final String SHADOW = "SHADOW";
    private final MobileAnalyticsHelper mMobileAnalyticsHelper;
    private final RemoteConfigEvaluationStrategy mPrimary;
    private final RemoteConfigEvaluationStrategy mShadow;
    private final String mTreatment;

    public RemoteConfigEvaluationStrategyShadow(RemoteConfigEvaluationStrategy remoteConfigEvaluationStrategy, RemoteConfigEvaluationStrategy remoteConfigEvaluationStrategy2, MobileAnalyticsHelper mobileAnalyticsHelper, String str) {
        this.mPrimary = remoteConfigEvaluationStrategy;
        this.mShadow = remoteConfigEvaluationStrategy2;
        this.mMobileAnalyticsHelper = mobileAnalyticsHelper;
        this.mTreatment = str;
    }

    private <T> void emitMetrics(RemoteConfigId remoteConfigId, T t2, T t3) {
        EventNames eventNames = EventNames.APP_SET_CONFIG;
        RabbitMetric rabbitMetric = new RabbitMetric(eventNames);
        EventAttributes eventAttributes = EventAttributes.CONFIG_KEY;
        rabbitMetric.addAttribute(eventAttributes, remoteConfigId.getId());
        EventAttributes eventAttributes2 = EventAttributes.CONFIG_VALUE;
        rabbitMetric.addAttribute(eventAttributes2, String.valueOf(t2));
        EventAttributes eventAttributes3 = EventAttributes.DESCRIPTION;
        rabbitMetric.addAttribute(eventAttributes3, ACTUAL);
        EventAttributes eventAttributes4 = EventAttributes.LAUNCH_TYPE;
        rabbitMetric.addAttribute(eventAttributes4, this.mTreatment);
        this.mMobileAnalyticsHelper.record(rabbitMetric);
        RabbitMetric rabbitMetric2 = new RabbitMetric(eventNames);
        rabbitMetric2.addAttribute(eventAttributes, remoteConfigId.getId());
        rabbitMetric2.addAttribute(eventAttributes2, String.valueOf(t3));
        rabbitMetric2.addAttribute(eventAttributes3, SHADOW);
        rabbitMetric.addAttribute(eventAttributes4, this.mTreatment);
        this.mMobileAnalyticsHelper.record(rabbitMetric2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amazon.rabbit.android.data.remoteconfig.RemoteConfigEvaluationStrategy
    public <T> T getFeatureValue(RemoteConfigId remoteConfigId, Class<T> cls) {
        T t2 = (T) this.mPrimary.getFeatureValue(remoteConfigId, cls);
        Object featureValue = this.mShadow.getFeatureValue(remoteConfigId, cls);
        if (!Objects.equals(t2, featureValue)) {
            RLog.i(LOG_TAG, "Value and Shadow value are not same");
            emitMetrics(remoteConfigId, t2, featureValue);
        }
        return t2;
    }
}
