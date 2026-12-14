package com.amazon.rabbit.android.driversafety.hazardrefresh;

import a.B$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HazardRefreshPayload.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J_\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006("}, d2 = {"Lcom/amazon/rabbit/android/driversafety/hazardrefresh/HazardRefreshPayloadInput;", "", "category", "", "appVersion", "deviceType", "locale", "countryCode", "companyType", "submittedFeedback", "", "Lcom/amazon/rabbit/android/driversafety/hazardrefresh/HazardRefreshPayloadSubmittedFeedback;", "featureSpecificData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "getAppVersion", "getDeviceType", "getLocale", "getCountryCode", "getCompanyType", "getSubmittedFeedback", "()Ljava/util/List;", "getFeatureSpecificData", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitHazardFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HazardRefreshPayloadInput {
    private final String appVersion;
    private final String category;
    private final String companyType;
    private final String countryCode;
    private final String deviceType;
    private final String featureSpecificData;
    private final String locale;
    private final List<HazardRefreshPayloadSubmittedFeedback> submittedFeedback;

    public HazardRefreshPayloadInput(String category, String appVersion, String deviceType, String locale, String countryCode, String companyType, List<HazardRefreshPayloadSubmittedFeedback> submittedFeedback, String featureSpecificData) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(companyType, "companyType");
        Intrinsics.checkNotNullParameter(submittedFeedback, "submittedFeedback");
        Intrinsics.checkNotNullParameter(featureSpecificData, "featureSpecificData");
        this.category = category;
        this.appVersion = appVersion;
        this.deviceType = deviceType;
        this.locale = locale;
        this.countryCode = countryCode;
        this.companyType = companyType;
        this.submittedFeedback = submittedFeedback;
        this.featureSpecificData = featureSpecificData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HazardRefreshPayloadInput copy$default(HazardRefreshPayloadInput hazardRefreshPayloadInput, String str, String str2, String str3, String str4, String str5, String str6, List list, String str7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = hazardRefreshPayloadInput.category;
        }
        if ((i2 & 2) != 0) {
            str2 = hazardRefreshPayloadInput.appVersion;
        }
        if ((i2 & 4) != 0) {
            str3 = hazardRefreshPayloadInput.deviceType;
        }
        if ((i2 & 8) != 0) {
            str4 = hazardRefreshPayloadInput.locale;
        }
        if ((i2 & 16) != 0) {
            str5 = hazardRefreshPayloadInput.countryCode;
        }
        if ((i2 & 32) != 0) {
            str6 = hazardRefreshPayloadInput.companyType;
        }
        if ((i2 & 64) != 0) {
            list = hazardRefreshPayloadInput.submittedFeedback;
        }
        if ((i2 & 128) != 0) {
            str7 = hazardRefreshPayloadInput.featureSpecificData;
        }
        List list2 = list;
        String str8 = str7;
        String str9 = str5;
        String str10 = str6;
        return hazardRefreshPayloadInput.copy(str, str2, str3, str4, str9, str10, list2, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeviceType() {
        return this.deviceType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCompanyType() {
        return this.companyType;
    }

    public final List<HazardRefreshPayloadSubmittedFeedback> component7() {
        return this.submittedFeedback;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFeatureSpecificData() {
        return this.featureSpecificData;
    }

    public final HazardRefreshPayloadInput copy(String category, String appVersion, String deviceType, String locale, String countryCode, String companyType, List<HazardRefreshPayloadSubmittedFeedback> submittedFeedback, String featureSpecificData) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(companyType, "companyType");
        Intrinsics.checkNotNullParameter(submittedFeedback, "submittedFeedback");
        Intrinsics.checkNotNullParameter(featureSpecificData, "featureSpecificData");
        return new HazardRefreshPayloadInput(category, appVersion, deviceType, locale, countryCode, companyType, submittedFeedback, featureSpecificData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HazardRefreshPayloadInput)) {
            return false;
        }
        HazardRefreshPayloadInput hazardRefreshPayloadInput = (HazardRefreshPayloadInput) other;
        return Intrinsics.areEqual(this.category, hazardRefreshPayloadInput.category) && Intrinsics.areEqual(this.appVersion, hazardRefreshPayloadInput.appVersion) && Intrinsics.areEqual(this.deviceType, hazardRefreshPayloadInput.deviceType) && Intrinsics.areEqual(this.locale, hazardRefreshPayloadInput.locale) && Intrinsics.areEqual(this.countryCode, hazardRefreshPayloadInput.countryCode) && Intrinsics.areEqual(this.companyType, hazardRefreshPayloadInput.companyType) && Intrinsics.areEqual(this.submittedFeedback, hazardRefreshPayloadInput.submittedFeedback) && Intrinsics.areEqual(this.featureSpecificData, hazardRefreshPayloadInput.featureSpecificData);
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getCompanyType() {
        return this.companyType;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getDeviceType() {
        return this.deviceType;
    }

    public final String getFeatureSpecificData() {
        return this.featureSpecificData;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final List<HazardRefreshPayloadSubmittedFeedback> getSubmittedFeedback() {
        return this.submittedFeedback;
    }

    public int hashCode() {
        return this.featureSpecificData.hashCode() + B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.category.hashCode() * 31, 31, this.appVersion), 31, this.deviceType), 31, this.locale), 31, this.countryCode), 31, this.companyType), 31, this.submittedFeedback);
    }

    public String toString() {
        String str = this.category;
        String str2 = this.appVersion;
        String str3 = this.deviceType;
        String str4 = this.locale;
        String str5 = this.countryCode;
        String str6 = this.companyType;
        List<HazardRefreshPayloadSubmittedFeedback> list = this.submittedFeedback;
        String str7 = this.featureSpecificData;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("HazardRefreshPayloadInput(category=", str, ", appVersion=", str2, ", deviceType=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", locale=", str4, ", countryCode=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", companyType=", str6, ", submittedFeedback=");
        return FloatFloatMap$$ExternalSyntheticOutline0.m(", featureSpecificData=", str7, CrashDetailKeys.CLOSED_PARENTHESIS, sbM, list);
    }
}
