package com.amazon.rabbit.android.data.feedback.model;

import a.B$$ExternalSyntheticOutline0;
import a.C0742g$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BusinessHourInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J_\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006("}, d2 = {"Lcom/amazon/rabbit/android/data/feedback/model/BusinessHourInput;", "", "locale", "", "appVersion", "featureSpecificData", "submittedFeedback", "", "Lcom/amazon/rabbit/android/data/feedback/model/BusinessHourSubmittedFeedback;", "deviceType", "companyType", "countryCode", "category", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLocale", "()Ljava/lang/String;", "getAppVersion", "getFeatureSpecificData", "getSubmittedFeedback", "()Ljava/util/List;", "getDeviceType", "getCompanyType", "getCountryCode", "getCategory", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BusinessHourInput {
    public static final int $stable = 8;

    @SerializedName("appVersion")
    private final String appVersion;

    @SerializedName("category")
    private final String category;

    @SerializedName("companyType")
    private final String companyType;

    @SerializedName("countryCode")
    private final String countryCode;

    @SerializedName("deviceType")
    private final String deviceType;

    @SerializedName("featureSpecificData")
    private final String featureSpecificData;

    @SerializedName("locale")
    private final String locale;

    @SerializedName("submittedFeedback")
    private final List<BusinessHourSubmittedFeedback> submittedFeedback;

    public BusinessHourInput(String locale, String appVersion, String featureSpecificData, List<BusinessHourSubmittedFeedback> submittedFeedback, String deviceType, String companyType, String countryCode, String category) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(featureSpecificData, "featureSpecificData");
        Intrinsics.checkNotNullParameter(submittedFeedback, "submittedFeedback");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(companyType, "companyType");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(category, "category");
        this.locale = locale;
        this.appVersion = appVersion;
        this.featureSpecificData = featureSpecificData;
        this.submittedFeedback = submittedFeedback;
        this.deviceType = deviceType;
        this.companyType = companyType;
        this.countryCode = countryCode;
        this.category = category;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BusinessHourInput copy$default(BusinessHourInput businessHourInput, String str, String str2, String str3, List list, String str4, String str5, String str6, String str7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = businessHourInput.locale;
        }
        if ((i2 & 2) != 0) {
            str2 = businessHourInput.appVersion;
        }
        if ((i2 & 4) != 0) {
            str3 = businessHourInput.featureSpecificData;
        }
        if ((i2 & 8) != 0) {
            list = businessHourInput.submittedFeedback;
        }
        if ((i2 & 16) != 0) {
            str4 = businessHourInput.deviceType;
        }
        if ((i2 & 32) != 0) {
            str5 = businessHourInput.companyType;
        }
        if ((i2 & 64) != 0) {
            str6 = businessHourInput.countryCode;
        }
        if ((i2 & 128) != 0) {
            str7 = businessHourInput.category;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        return businessHourInput.copy(str, str2, str3, list, str10, str11, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFeatureSpecificData() {
        return this.featureSpecificData;
    }

    public final List<BusinessHourSubmittedFeedback> component4() {
        return this.submittedFeedback;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeviceType() {
        return this.deviceType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCompanyType() {
        return this.companyType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    public final BusinessHourInput copy(String locale, String appVersion, String featureSpecificData, List<BusinessHourSubmittedFeedback> submittedFeedback, String deviceType, String companyType, String countryCode, String category) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(featureSpecificData, "featureSpecificData");
        Intrinsics.checkNotNullParameter(submittedFeedback, "submittedFeedback");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(companyType, "companyType");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(category, "category");
        return new BusinessHourInput(locale, appVersion, featureSpecificData, submittedFeedback, deviceType, companyType, countryCode, category);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BusinessHourInput)) {
            return false;
        }
        BusinessHourInput businessHourInput = (BusinessHourInput) other;
        return Intrinsics.areEqual(this.locale, businessHourInput.locale) && Intrinsics.areEqual(this.appVersion, businessHourInput.appVersion) && Intrinsics.areEqual(this.featureSpecificData, businessHourInput.featureSpecificData) && Intrinsics.areEqual(this.submittedFeedback, businessHourInput.submittedFeedback) && Intrinsics.areEqual(this.deviceType, businessHourInput.deviceType) && Intrinsics.areEqual(this.companyType, businessHourInput.companyType) && Intrinsics.areEqual(this.countryCode, businessHourInput.countryCode) && Intrinsics.areEqual(this.category, businessHourInput.category);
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

    public final List<BusinessHourSubmittedFeedback> getSubmittedFeedback() {
        return this.submittedFeedback;
    }

    public int hashCode() {
        return this.category.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.locale.hashCode() * 31, 31, this.appVersion), 31, this.featureSpecificData), 31, this.submittedFeedback), 31, this.deviceType), 31, this.companyType), 31, this.countryCode);
    }

    public String toString() {
        String str = this.locale;
        String str2 = this.appVersion;
        String str3 = this.featureSpecificData;
        List<BusinessHourSubmittedFeedback> list = this.submittedFeedback;
        String str4 = this.deviceType;
        String str5 = this.companyType;
        String str6 = this.countryCode;
        String str7 = this.category;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("BusinessHourInput(locale=", str, ", appVersion=", str2, ", featureSpecificData=");
        D$$ExternalSyntheticOutline1.m(str3, ", submittedFeedback=", ", deviceType=", sbM, list);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str4, ", companyType=", str5, ", countryCode=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str6, ", category=", str7, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
