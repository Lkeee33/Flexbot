package com.amazonaws.mobileconnectors.amazonmobileanalytics;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public interface EventClient {
    void addGlobalAttribute(String str, String str2);

    void addGlobalAttribute(String str, String str2, String str3);

    void addGlobalMetric(String str, Double d2);

    void addGlobalMetric(String str, String str2, Double d2);

    AnalyticsEvent createEvent(String str);

    void recordEvent(AnalyticsEvent analyticsEvent);

    void removeGlobalAttribute(String str);

    void removeGlobalAttribute(String str, String str2);

    void removeGlobalMetric(String str);

    void removeGlobalMetric(String str, String str2);

    void submitEvents();
}
