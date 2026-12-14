package com.amazon.majixplatform.metrics.gson;

import android.os.Build;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import com.amazonaws.cognito.clientcontext.datacollection.DataRecordKey;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidDeviceDetails.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0003\u000b\f\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\b\u0018\u00010\bR\u00020\u00008\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\t\u001a\b\u0018\u00010\nR\u00020\u00008\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/majixplatform/metrics/gson/AndroidDeviceDetails;", "", "<init>", "()V", "deviceModel", "", "deviceMake", "locale", "Lcom/amazon/majixplatform/metrics/gson/AndroidDeviceDetails$Locale;", "platform", "Lcom/amazon/majixplatform/metrics/gson/AndroidDeviceDetails$Platform;", DataRecordKey.PLATFORM, "Locale", "Companion", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AndroidDeviceDetails {
    private static final String PLATFORM_NAME = "ANDROID";

    @SerializedName("model")
    private String deviceModel = Build.MODEL;

    @SerializedName(DeviceInformationInspector.MAKE)
    private String deviceMake = Build.MANUFACTURER;

    @SerializedName("locale")
    private Locale locale = new Locale();

    @SerializedName("platform")
    private Platform platform = new Platform();

    /* JADX INFO: compiled from: AndroidDeviceDetails.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\f\u001a\u00020\u0005H\u0096\u0080\u0004R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/amazon/majixplatform/metrics/gson/AndroidDeviceDetails$Locale;", "", "<init>", "(Lcom/amazon/majixplatform/metrics/gson/AndroidDeviceDetails;)V", EzetapConstants.CODE, "", "getCode", "()Ljava/lang/String;", "country", "getCountry", DeviceInformationInspector.LANGUAGE, "getLanguage", "toString", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class Locale {

        @SerializedName(EzetapConstants.CODE)
        private final String code;

        @SerializedName("country")
        private final String country;

        @SerializedName(DeviceInformationInspector.LANGUAGE)
        private final String language;

        public Locale() {
            java.util.Locale locale = java.util.Locale.getDefault();
            String string = locale.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.code = string;
            String country = locale.getCountry();
            Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
            this.country = country;
            String language = locale.getLanguage();
            Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
            this.language = language;
        }

        public final String getCode() {
            return this.code;
        }

        public final String getCountry() {
            return this.country;
        }

        public final String getLanguage() {
            return this.language;
        }

        public String toString() {
            return this.code;
        }
    }

    /* JADX INFO: compiled from: AndroidDeviceDetails.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/majixplatform/metrics/gson/AndroidDeviceDetails$Platform;", "", "<init>", "(Lcom/amazon/majixplatform/metrics/gson/AndroidDeviceDetails;)V", "name", "", "getName", "()Ljava/lang/String;", "version", "getVersion", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class Platform {

        @SerializedName("name")
        private final String name = "ANDROID";

        @SerializedName("version")
        private final String version;

        public Platform() {
            String RELEASE = Build.VERSION.RELEASE;
            Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
            this.version = RELEASE;
        }

        public final String getName() {
            return this.name;
        }

        public final String getVersion() {
            return this.version;
        }
    }
}
