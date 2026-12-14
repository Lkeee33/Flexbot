package com.amazon.feedback.models;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.communication.iris.models.FeedbackData;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackDataModels.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003Je\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012¨\u0006*"}, d2 = {"Lcom/amazon/feedback/models/DeliveryInstructionFeedbackInput;", "", "feedbackData", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackData;", "featureSpecificData", "", "topic", "category", "appVersion", "companyType", "deviceType", "locale", "mediaReferenceId", "<init>", "(Lcom/amazon/rabbit/android/communication/iris/models/FeedbackData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFeedbackData", "()Lcom/amazon/rabbit/android/communication/iris/models/FeedbackData;", "getFeatureSpecificData", "()Ljava/lang/String;", "getTopic", "getCategory", "getAppVersion", "getCompanyType", "getDeviceType", "getLocale", "getMediaReferenceId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDeliveryInstructionFeedbackIngress-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeliveryInstructionFeedbackInput {

    @SerializedName("appVersion")
    private final String appVersion;

    @SerializedName("category")
    private final String category;

    @SerializedName("companyType")
    private final String companyType;

    @SerializedName("deviceType")
    private final String deviceType;

    @SerializedName("featureSpecificData")
    private final String featureSpecificData;

    @SerializedName("feedbackData")
    private final FeedbackData feedbackData;

    @SerializedName("locale")
    private final String locale;

    @SerializedName("mediaReferenceId")
    private final String mediaReferenceId;

    @SerializedName("topic")
    private final String topic;

    public DeliveryInstructionFeedbackInput(FeedbackData feedbackData, String featureSpecificData, String topic, String category, String appVersion, String companyType, String deviceType, String locale, String str) {
        Intrinsics.checkNotNullParameter(feedbackData, "feedbackData");
        Intrinsics.checkNotNullParameter(featureSpecificData, "featureSpecificData");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(companyType, "companyType");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(locale, "locale");
        this.feedbackData = feedbackData;
        this.featureSpecificData = featureSpecificData;
        this.topic = topic;
        this.category = category;
        this.appVersion = appVersion;
        this.companyType = companyType;
        this.deviceType = deviceType;
        this.locale = locale;
        this.mediaReferenceId = str;
    }

    public /* synthetic */ DeliveryInstructionFeedbackInput(FeedbackData feedbackData, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(feedbackData, str, str2, str3, str4, str5, str6, str7, (i2 & 256) != 0 ? null : str8);
    }

    public static /* synthetic */ DeliveryInstructionFeedbackInput copy$default(DeliveryInstructionFeedbackInput deliveryInstructionFeedbackInput, FeedbackData feedbackData, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            feedbackData = deliveryInstructionFeedbackInput.feedbackData;
        }
        if ((i2 & 2) != 0) {
            str = deliveryInstructionFeedbackInput.featureSpecificData;
        }
        if ((i2 & 4) != 0) {
            str2 = deliveryInstructionFeedbackInput.topic;
        }
        if ((i2 & 8) != 0) {
            str3 = deliveryInstructionFeedbackInput.category;
        }
        if ((i2 & 16) != 0) {
            str4 = deliveryInstructionFeedbackInput.appVersion;
        }
        if ((i2 & 32) != 0) {
            str5 = deliveryInstructionFeedbackInput.companyType;
        }
        if ((i2 & 64) != 0) {
            str6 = deliveryInstructionFeedbackInput.deviceType;
        }
        if ((i2 & 128) != 0) {
            str7 = deliveryInstructionFeedbackInput.locale;
        }
        if ((i2 & 256) != 0) {
            str8 = deliveryInstructionFeedbackInput.mediaReferenceId;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        String str13 = str4;
        String str14 = str2;
        return deliveryInstructionFeedbackInput.copy(feedbackData, str, str14, str3, str13, str11, str12, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FeedbackData getFeedbackData() {
        return this.feedbackData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFeatureSpecificData() {
        return this.featureSpecificData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCompanyType() {
        return this.companyType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDeviceType() {
        return this.deviceType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMediaReferenceId() {
        return this.mediaReferenceId;
    }

    public final DeliveryInstructionFeedbackInput copy(FeedbackData feedbackData, String featureSpecificData, String topic, String category, String appVersion, String companyType, String deviceType, String locale, String mediaReferenceId) {
        Intrinsics.checkNotNullParameter(feedbackData, "feedbackData");
        Intrinsics.checkNotNullParameter(featureSpecificData, "featureSpecificData");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(companyType, "companyType");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(locale, "locale");
        return new DeliveryInstructionFeedbackInput(feedbackData, featureSpecificData, topic, category, appVersion, companyType, deviceType, locale, mediaReferenceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryInstructionFeedbackInput)) {
            return false;
        }
        DeliveryInstructionFeedbackInput deliveryInstructionFeedbackInput = (DeliveryInstructionFeedbackInput) other;
        return Intrinsics.areEqual(this.feedbackData, deliveryInstructionFeedbackInput.feedbackData) && Intrinsics.areEqual(this.featureSpecificData, deliveryInstructionFeedbackInput.featureSpecificData) && Intrinsics.areEqual(this.topic, deliveryInstructionFeedbackInput.topic) && Intrinsics.areEqual(this.category, deliveryInstructionFeedbackInput.category) && Intrinsics.areEqual(this.appVersion, deliveryInstructionFeedbackInput.appVersion) && Intrinsics.areEqual(this.companyType, deliveryInstructionFeedbackInput.companyType) && Intrinsics.areEqual(this.deviceType, deliveryInstructionFeedbackInput.deviceType) && Intrinsics.areEqual(this.locale, deliveryInstructionFeedbackInput.locale) && Intrinsics.areEqual(this.mediaReferenceId, deliveryInstructionFeedbackInput.mediaReferenceId);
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

    public final String getDeviceType() {
        return this.deviceType;
    }

    public final String getFeatureSpecificData() {
        return this.featureSpecificData;
    }

    public final FeedbackData getFeedbackData() {
        return this.feedbackData;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final String getMediaReferenceId() {
        return this.mediaReferenceId;
    }

    public final String getTopic() {
        return this.topic;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.feedbackData.hashCode() * 31, 31, this.featureSpecificData), 31, this.topic), 31, this.category), 31, this.appVersion), 31, this.companyType), 31, this.deviceType), 31, this.locale);
        String str = this.mediaReferenceId;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        FeedbackData feedbackData = this.feedbackData;
        String str = this.featureSpecificData;
        String str2 = this.topic;
        String str3 = this.category;
        String str4 = this.appVersion;
        String str5 = this.companyType;
        String str6 = this.deviceType;
        String str7 = this.locale;
        String str8 = this.mediaReferenceId;
        StringBuilder sb = new StringBuilder("DeliveryInstructionFeedbackInput(feedbackData=");
        sb.append(feedbackData);
        sb.append(", featureSpecificData=");
        sb.append(str);
        sb.append(", topic=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", category=", str3, ", appVersion=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str4, ", companyType=", str5, ", deviceType=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str6, ", locale=", str7, ", mediaReferenceId=");
        return G$$ExternalSyntheticOutline0.m(sb, str8, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
