package com.amazon.rabbit.android.log.metrics.mobileanalytics;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;
import com.google.common.base.Strings;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes28.dex */
@Singleton
public class PersistedAmaData {
    public static final String LAST_KNOWN_AMZN_REGION_ID = "last_known_amzn_region_id";
    public static final String LAST_KNOWN_COUNTRY_OF_RESIDENCE = "last_known_country_of_residence";
    public static final String LAST_KNOWN_MARKETPLACE = "last_known_marketplace";
    public static final String LAST_KNOWN_REGION_ID = "last_known_region_id";
    public static final String LAST_KNOWN_SERVICE_AREA_ID = "last_known_service_area_id";
    public static final String LAST_KNOWN_SESSION_ID = "last_known_session_id";
    public static final String LAST_KNOWN_TRANSPORTER_DELIVERY_STATION = "last_known_transporter_delivery_station";
    public static final String LAST_KNOWN_TRANSPORTER_ID = "last_known_transporter_id";
    public static final String LAST_KNOWN_TRANSPORTER_TYPE = "last_known_transporter_type";
    private final SharedPreferences prefs;

    @Target({ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface AttributeKey {
    }

    @Inject
    public PersistedAmaData(Context context) {
        this(context.getSharedPreferences("ama_attribute_prefs", 0));
    }

    public PersistedAmaData(SharedPreferences sharedPreferences) {
        this.prefs = sharedPreferences;
    }

    public static String attributeKeyFrom(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "last_known_transporter_delivery_station":
                return LAST_KNOWN_TRANSPORTER_DELIVERY_STATION;
            case "last_known_transporter_type":
                return LAST_KNOWN_TRANSPORTER_TYPE;
            case "last_known_marketplace":
                return LAST_KNOWN_MARKETPLACE;
            case "last_known_transporter_id":
                return LAST_KNOWN_TRANSPORTER_ID;
            case "last_known_amzn_region_id":
                return LAST_KNOWN_AMZN_REGION_ID;
            case "last_known_service_area_id":
                return LAST_KNOWN_SERVICE_AREA_ID;
            case "last_known_session_id":
                return LAST_KNOWN_SESSION_ID;
            case "last_known_country_of_residence":
                return LAST_KNOWN_COUNTRY_OF_RESIDENCE;
            case "last_known_region_id":
                return LAST_KNOWN_REGION_ID;
            default:
                return null;
        }
    }

    @NonNull
    public String getAttribute(String str) {
        return Strings.isNullOrEmpty(str) ? "" : this.prefs.getString(str, "");
    }

    public void setAttribute(String str, String str2) {
        if (Strings.isNullOrEmpty(str) || Strings.isNullOrEmpty(str2)) {
            return;
        }
        MAPAuthenticator$3$$ExternalSyntheticOutline0.m(this.prefs, str, str2);
    }
}
