package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.configuration;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public interface Configuration {
    Boolean getBoolean(String str);

    Double getDouble(String str);

    Integer getInt(String str);

    Long getLong(String str);

    Short getShort(String str);

    String getString(String str);

    Boolean optBoolean(String str, Boolean bool);

    Double optDouble(String str, Double d2);

    Integer optInt(String str, Integer num);

    Long optLong(String str, Long l2);

    Short optShort(String str, Short sh);

    String optString(String str, String str2);
}
