package com.amazon.rabbit.android.business.spoo;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.util.CollectionUtils;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes28.dex */
@Singleton
public class SpooIdVerifiedDeliveryMetricUtils {
    public static final String SPOO_SCAN_RESEQUENCE = "spoo_scan_resequence";
    static final String SPOO_VERIFICATION = "spoo_verification";
    private static final String TAG = "SpooIdVerifiedDeliveryMetricUtils";
    static final String WORKFLOW_SPOO_VERIFIED_DELIVERY = "spoo_verified_delivery";

    @NonNull
    MobileAnalyticsHelper mMobileAnalyticsHelper;

    @Inject
    public SpooIdVerifiedDeliveryMetricUtils(MobileAnalyticsHelper mobileAnalyticsHelper) {
        this.mMobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    public void recordSpooVerificationScanCompleteForOtpRefactorFlowMetrics(List<String> list, boolean z2) {
        if (CollectionUtils.isNullOrEmpty(list)) {
            RLog.e(TAG, "recordSpooVerificationScanCompleteForOtpRefactorFlowMetrics : TRList is empty");
            return;
        }
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_COMPLETED_WORKFLOW);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, WORKFLOW_SPOO_VERIFIED_DELIVERY);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, SPOO_VERIFICATION);
        rabbitMetric.addAttribute(EventAttributes.SCANNABLE_ID, TextUtils.join(",", list));
        if (z2) {
            rabbitMetric.addSuccessMetric();
        } else {
            rabbitMetric.addFailureMetric();
        }
        this.mMobileAnalyticsHelper.record(rabbitMetric);
    }

    public void recordSpooVerificationScanCompleteMetrics(List<String> list, String str, String str2, boolean z2) {
        if (CollectionUtils.isNullOrEmpty(list)) {
            RLog.e(TAG, "recordSpooVerificationScanCompleteMetrics : TRList is empty");
            return;
        }
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_COMPLETED_WORKFLOW);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, WORKFLOW_SPOO_VERIFIED_DELIVERY);
        rabbitMetric.addAttribute(EventAttributes.STOP_ID, str);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, str2);
        rabbitMetric.addAttribute(EventAttributes.SCANNABLE_ID, TextUtils.join(",", list));
        if (z2) {
            rabbitMetric.addSuccessMetric();
        } else {
            rabbitMetric.addFailureMetric();
        }
        this.mMobileAnalyticsHelper.record(rabbitMetric);
    }

    public void recordSpooVerificationStartForOtpRefactorFlowMetrics(List<String> list) {
        if (CollectionUtils.isNullOrEmpty(list)) {
            RLog.e(TAG, "recordSpooVerificationStartForOtpRefactorFlowMetrics : TRList is empty");
            return;
        }
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_STARTED_WORKFLOW);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, WORKFLOW_SPOO_VERIFIED_DELIVERY);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, SPOO_VERIFICATION);
        rabbitMetric.addAttribute(EventAttributes.SCANNABLE_ID, TextUtils.join(",", list));
        this.mMobileAnalyticsHelper.record(rabbitMetric);
    }

    public void recordSpooVerificationStartMetrics(List<String> list, String str, String str2) {
        if (CollectionUtils.isNullOrEmpty(list)) {
            RLog.e(TAG, "recordSpooVerificationStartMetrics : TRList is empty");
            return;
        }
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_STARTED_WORKFLOW);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, WORKFLOW_SPOO_VERIFIED_DELIVERY);
        rabbitMetric.addAttribute(EventAttributes.STOP_ID, str);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, str2);
        rabbitMetric.addAttribute(EventAttributes.SCANNABLE_ID, TextUtils.join(",", list));
        this.mMobileAnalyticsHelper.record(rabbitMetric);
    }
}
