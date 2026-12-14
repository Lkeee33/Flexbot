package com.amazon.rabbit.android.log.crash;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelperImpl;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class CrashRecoveryCheckerImpl implements CrashRecoveryChecker {
    private static final double FIVE_MINUTES = 300000.0d;
    private static final String TAG = "CrashRecoveryCheckerImpl";
    private final SharedPreferences mCrashRecoveryPreferences;
    private final MobileAnalyticsHelper mMobileAnalyticsHelper;

    @Inject
    public CrashRecoveryCheckerImpl(Context context, MobileAnalyticsHelper mobileAnalyticsHelper) {
        this(context.getSharedPreferences(CrashDetailKeys.CRASH_DETAILS_PREFERENCE_KEY, 0), mobileAnalyticsHelper);
    }

    public CrashRecoveryCheckerImpl(SharedPreferences sharedPreferences, MobileAnalyticsHelper mobileAnalyticsHelper) {
        this.mCrashRecoveryPreferences = sharedPreferences;
        this.mMobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    @Override // com.amazon.rabbit.android.log.crash.CrashRecoveryChecker
    public void pushCrashTimeMetricsIntoAMA() {
        if (this.mCrashRecoveryPreferences.contains(CrashDetailKeys.CLASS_NAME) && this.mCrashRecoveryPreferences.contains(CrashDetailKeys.CRASH_HAPPENED_TIME)) {
            this.mCrashRecoveryPreferences.getString(CrashDetailKeys.CLASS_NAME, "");
            long jCurrentTimeMillis = System.currentTimeMillis() - this.mCrashRecoveryPreferences.getLong(CrashDetailKeys.CRASH_HAPPENED_TIME, 0L);
            if (jCurrentTimeMillis > FIVE_MINUTES || jCurrentTimeMillis < 0) {
                zzaz$$ExternalSyntheticOutline0.m(this.mCrashRecoveryPreferences);
                return;
            }
            RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_HAS_RECOVERED_FROM_CRASH);
            rabbitMetric.addAttribute(EventAttributes.CRASH_LOCATION, this.mCrashRecoveryPreferences.getString(CrashDetailKeys.CRASH_LOCATION, ""));
            rabbitMetric.addAttribute(EventAttributes.CRASH_EXCEPTION_CLASS, this.mCrashRecoveryPreferences.getString(CrashDetailKeys.CRASH_EXCEPTION_CLASS, ""));
            rabbitMetric.addAttribute(EventAttributes.CRASH_EXCEPTION_MESSAGE, this.mCrashRecoveryPreferences.getString(CrashDetailKeys.CRASH_EXCEPTION_MESSAGE, ""));
            rabbitMetric.addAttribute(EventAttributes.CRASH_UUID, this.mCrashRecoveryPreferences.getString(CrashDetailKeys.CRASH_UUID, ""));
            rabbitMetric.addAttribute(EventAttributes.APP_LAYER, this.mCrashRecoveryPreferences.getString(CrashDetailKeys.APP_LAYER, ""));
            rabbitMetric.addAttribute(EventAttributes.ENCRYPTION_KEY_RETRIEVAL_STRATEGY, this.mCrashRecoveryPreferences.getString(CrashDetailKeys.CRASH_ENCRYPTION_KEY_RETRIEVAL_STRATEGY, ""));
            rabbitMetric.addMetric(EventMetrics.DURATION, (Number) Long.valueOf(jCurrentTimeMillis));
            for (EventAttributes eventAttributes : MobileAnalyticsHelperImpl.defaultAttributeKeys()) {
                rabbitMetric.addAttribute(eventAttributes, this.mCrashRecoveryPreferences.getString(eventAttributes.toString(), ""));
            }
            zzaz$$ExternalSyntheticOutline0.m(this.mCrashRecoveryPreferences);
            this.mMobileAnalyticsHelper.record(rabbitMetric);
        }
    }
}
