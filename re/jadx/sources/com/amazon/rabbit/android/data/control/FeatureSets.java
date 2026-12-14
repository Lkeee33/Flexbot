package com.amazon.rabbit.android.data.control;

import com.amazon.rabbit.android.shared.rabbitfeature.RabbitFeature;
import com.google.common.collect.ImmutableSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class FeatureSets {
    static final Set<RabbitFeature> AMZL_DSP_FEATURE_SET;
    static final Set<RabbitFeature> CSP_FEATURE_SET;
    static final Set<RabbitFeature> HOUDINI_DSP_FEATURE_SET;
    static final Set<RabbitFeature> MFN_DSP_FEATURE_SET;
    static final Set<RabbitFeature> MIDDLE_MILE_DSP_FEATURE_SET;

    static {
        RabbitFeature rabbitFeature = RabbitFeature.MILEAGE;
        RabbitFeature rabbitFeature2 = RabbitFeature.BULK_PICKUP;
        RabbitFeature rabbitFeature3 = RabbitFeature.REATTEMPT_PICKUP;
        RabbitFeature rabbitFeature4 = RabbitFeature.SHOW_PACKAGE_COUNT;
        RabbitFeature rabbitFeature5 = RabbitFeature.AMAZON_OFFLINE_MAPS;
        RabbitFeature rabbitFeature6 = RabbitFeature.COD_SUMMARY;
        RabbitFeature rabbitFeature7 = RabbitFeature.MANUAL_STATION_STOP_GENERATION;
        RabbitFeature rabbitFeature8 = RabbitFeature.NEW_PICKUP_ALERTS;
        RabbitFeature rabbitFeature9 = RabbitFeature.ROUTING;
        RabbitFeature rabbitFeature10 = RabbitFeature.VIRTUAL_ID;
        RabbitFeature rabbitFeature11 = RabbitFeature.KYC_VERIFICATION;
        RabbitFeature rabbitFeature12 = RabbitFeature.ONBOARDING;
        AMZL_DSP_FEATURE_SET = ImmutableSet.of(rabbitFeature, rabbitFeature2, rabbitFeature3, rabbitFeature4, rabbitFeature5, rabbitFeature6, rabbitFeature7, rabbitFeature8, rabbitFeature9, rabbitFeature10, rabbitFeature11, rabbitFeature12);
        MIDDLE_MILE_DSP_FEATURE_SET = ImmutableSet.of(rabbitFeature2, rabbitFeature4, rabbitFeature9);
        RabbitFeature rabbitFeature13 = RabbitFeature.STAGING_AREA;
        RabbitFeature rabbitFeature14 = RabbitFeature.EXTERNAL_MAPS_AVAILABLE;
        RabbitFeature rabbitFeature15 = RabbitFeature.SHOW_TIMING_INFO;
        HOUDINI_DSP_FEATURE_SET = ImmutableSet.of(rabbitFeature13, rabbitFeature14, rabbitFeature15, rabbitFeature6, rabbitFeature9, rabbitFeature5, rabbitFeature10, rabbitFeature11, rabbitFeature12);
        MFN_DSP_FEATURE_SET = ImmutableSet.of(rabbitFeature4, RabbitFeature.DEFAULT_TO_PICKUP, RabbitFeature.NO_MAPS, RabbitFeature.CALL_FIPS_FOR_RELATED_TRS, RabbitFeature.SHOW_APP_NAME_ON_HOME_SCREEN, RabbitFeature.SELF_ASSIGN_C_RETURN, RabbitFeature.SHOW_PHONE_DIALER_FOR_SUPPORT, rabbitFeature3);
        CSP_FEATURE_SET = ImmutableSet.of(RabbitFeature.SCHEDULING, rabbitFeature12, rabbitFeature15, RabbitFeature.EARNINGS, RabbitFeature.FAQ, rabbitFeature10, rabbitFeature6, RabbitFeature.INSTANT_OFFERS, rabbitFeature9);
    }
}
