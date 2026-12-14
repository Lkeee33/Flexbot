package com.amazon.rabbit.androidPokedexLibrary.metric;

import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.AndroidPokedexLibraryStateMachineSynchronizer;
import com.amazon.rabbit.lapin.metric.LapinMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearningPortalMetrics.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u001a\u0014\u0010\u0004\u001a\u00020\u0001*\u00020\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u001a\u0014\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u001a\u0019\u0010\b\u001a\u00020\u0001*\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000b\u001a\u0014\u0010\f\u001a\u00020\u0001*\u00020\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u001a\u0012\u0010\u000e\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001\u001a\u000e\u0010\u0010\u001a\u0004\u0018\u00010\u0003*\u00020\u0001H\u0002\u001a\u000e\u0010\u0011\u001a\u0004\u0018\u00010\u0003*\u00020\u0001H\u0002\u001a\u000e\u0010\u0012\u001a\u0004\u0018\u00010\u0003*\u00020\u0001H\u0002¨\u0006\u0013"}, d2 = {"addLocaleToFilter", "Lcom/amazon/rabbit/lapin/metric/LapinMetric;", "locale", "", "addTransporterType", BaseTexMexInfoProvider.TRANSPORTER_TYPE, "addOperationalStatus", "status", "updateOperationalStatus", AndroidPokedexLibraryStateMachineSynchronizer.IS_ONBOARDING_USER, "", "(Lcom/amazon/rabbit/lapin/metric/LapinMetric;Ljava/lang/Boolean;)Lcom/amazon/rabbit/lapin/metric/LapinMetric;", "addLearningContentName", "name", "copyTransporterType", "other", "getTransporterType", "getLocale", "operationalStatus", "AndroidPokedexLibrary_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LearningPortalMetricsKt {
    public static final LapinMetric addLearningContentName(LapinMetric lapinMetric, String str) {
        Intrinsics.checkNotNullParameter(lapinMetric, "<this>");
        return lapinMetric.addExtraAttribute(EventAttributes.LEARNING_CONTENT_NAME, str);
    }

    public static final LapinMetric addLocaleToFilter(LapinMetric lapinMetric, String str) {
        Intrinsics.checkNotNullParameter(lapinMetric, "<this>");
        return lapinMetric.addExtraAttribute(EventAttributes.FILTER, str);
    }

    public static final LapinMetric addOperationalStatus(LapinMetric lapinMetric, String str) {
        Intrinsics.checkNotNullParameter(lapinMetric, "<this>");
        return lapinMetric.addExtraAttribute(EventAttributes.OPERATIONAL_STATUS, str);
    }

    public static final LapinMetric addTransporterType(LapinMetric lapinMetric, String str) {
        String upperCase;
        Intrinsics.checkNotNullParameter(lapinMetric, "<this>");
        EventAttributes eventAttributes = EventAttributes.TRANSPORTER_TYPE;
        if (str != null) {
            upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        return lapinMetric.addExtraAttribute(eventAttributes, upperCase);
    }

    public static final LapinMetric copyTransporterType(LapinMetric lapinMetric, LapinMetric other) {
        Intrinsics.checkNotNullParameter(lapinMetric, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return addTransporterType(lapinMetric, getTransporterType(other));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getLocale(LapinMetric lapinMetric) {
        return lapinMetric.getExtraAttribute(EventAttributes.FILTER);
    }

    private static final String getTransporterType(LapinMetric lapinMetric) {
        return lapinMetric.getExtraAttribute(EventAttributes.TRANSPORTER_TYPE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String operationalStatus(LapinMetric lapinMetric) {
        return lapinMetric.getExtraAttribute(EventAttributes.OPERATIONAL_STATUS);
    }

    public static final LapinMetric updateOperationalStatus(LapinMetric lapinMetric, Boolean bool) {
        Intrinsics.checkNotNullParameter(lapinMetric, "<this>");
        return Intrinsics.areEqual(bool, Boolean.TRUE) ? addOperationalStatus(lapinMetric, "ONBOARDING") : lapinMetric;
    }
}
