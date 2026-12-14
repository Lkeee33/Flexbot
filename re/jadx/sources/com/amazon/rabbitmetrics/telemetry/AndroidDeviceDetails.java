package com.amazon.rabbitmetrics.telemetry;

import android.os.Build;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazon.switchyard.logging.javax.inject.Inject;
import com.amazon.switchyard.logging.javax.inject.Singleton;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes17.dex */
@Singleton
class AndroidDeviceDetails {
    private static final String PLATFORM_NAME = "ANDROID";

    @SerializedName("model")
    private String deviceModel = Build.MODEL;

    @SerializedName(DeviceInformationInspector.MAKE)
    private String deviceMake = Build.MANUFACTURER;

    @SerializedName("locale")
    private Locale locale = new Locale();

    @SerializedName("platform")
    private Platform platform = new Platform();

    public class Locale {

        @SerializedName(EzetapConstants.CODE)
        final String code;

        @SerializedName("country")
        final String country;

        @SerializedName(DeviceInformationInspector.LANGUAGE)
        final String language;

        public Locale() {
            java.util.Locale locale = java.util.Locale.getDefault();
            this.code = locale.toString();
            this.country = locale.getCountry();
            this.language = locale.getLanguage();
        }

        public String getCode() {
            return this.code;
        }

        public String getCountry() {
            return this.country;
        }

        public String getLanguage() {
            return this.language;
        }

        public String toString() {
            return this.code;
        }
    }

    public class Platform {

        @SerializedName("name")
        final String name = "ANDROID";

        @SerializedName("version")
        final String version = Build.VERSION.RELEASE;

        public Platform() {
        }

        public String getName() {
            return "ANDROID";
        }

        public String getVersion() {
            return this.version;
        }
    }

    @Inject
    public AndroidDeviceDetails() {
    }

    public String getDeviceMake() {
        return this.deviceMake;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public Locale getLocale() {
        return this.locale;
    }

    public Platform getPlatform() {
        return this.platform;
    }
}
