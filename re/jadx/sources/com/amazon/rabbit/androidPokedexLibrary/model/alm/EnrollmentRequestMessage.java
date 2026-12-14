package com.amazon.rabbit.androidPokedexLibrary.model.alm;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.preparedeeplink.PrepareDeepLinkTaskHandlerInteractor;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnrollmentRequestMessage.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/EnrollmentRequestMessage;", "", "requestId", "", "locale", "driverType", "countryCode", PrepareDeepLinkTaskHandlerInteractor.LEARNING_OBJECT_FIELD_LEARNING_OBJECT_ID, "learningObjectInstanceId", "weblabs", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Weblabs;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Weblabs;)V", "getRequestId", "()Ljava/lang/String;", "getLocale", "getDriverType", "getCountryCode", "getLearningObjectId", "getLearningObjectInstanceId", "getWeblabs", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Weblabs;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EnrollmentRequestMessage {
    private final String countryCode;
    private final String driverType;
    private final String learningObjectId;
    private final String learningObjectInstanceId;
    private final String locale;
    private final String requestId;
    private final Weblabs weblabs;

    public EnrollmentRequestMessage(String requestId, String locale, String driverType, String countryCode, String learningObjectId, String learningObjectInstanceId, Weblabs weblabs) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(driverType, "driverType");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(learningObjectId, "learningObjectId");
        Intrinsics.checkNotNullParameter(learningObjectInstanceId, "learningObjectInstanceId");
        Intrinsics.checkNotNullParameter(weblabs, "weblabs");
        this.requestId = requestId;
        this.locale = locale;
        this.driverType = driverType;
        this.countryCode = countryCode;
        this.learningObjectId = learningObjectId;
        this.learningObjectInstanceId = learningObjectInstanceId;
        this.weblabs = weblabs;
    }

    public static /* synthetic */ EnrollmentRequestMessage copy$default(EnrollmentRequestMessage enrollmentRequestMessage, String str, String str2, String str3, String str4, String str5, String str6, Weblabs weblabs, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = enrollmentRequestMessage.requestId;
        }
        if ((i2 & 2) != 0) {
            str2 = enrollmentRequestMessage.locale;
        }
        if ((i2 & 4) != 0) {
            str3 = enrollmentRequestMessage.driverType;
        }
        if ((i2 & 8) != 0) {
            str4 = enrollmentRequestMessage.countryCode;
        }
        if ((i2 & 16) != 0) {
            str5 = enrollmentRequestMessage.learningObjectId;
        }
        if ((i2 & 32) != 0) {
            str6 = enrollmentRequestMessage.learningObjectInstanceId;
        }
        if ((i2 & 64) != 0) {
            weblabs = enrollmentRequestMessage.weblabs;
        }
        String str7 = str6;
        Weblabs weblabs2 = weblabs;
        String str8 = str5;
        String str9 = str3;
        return enrollmentRequestMessage.copy(str, str2, str9, str4, str8, str7, weblabs2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDriverType() {
        return this.driverType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLearningObjectId() {
        return this.learningObjectId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLearningObjectInstanceId() {
        return this.learningObjectInstanceId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Weblabs getWeblabs() {
        return this.weblabs;
    }

    public final EnrollmentRequestMessage copy(String requestId, String locale, String driverType, String countryCode, String learningObjectId, String learningObjectInstanceId, Weblabs weblabs) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(driverType, "driverType");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(learningObjectId, "learningObjectId");
        Intrinsics.checkNotNullParameter(learningObjectInstanceId, "learningObjectInstanceId");
        Intrinsics.checkNotNullParameter(weblabs, "weblabs");
        return new EnrollmentRequestMessage(requestId, locale, driverType, countryCode, learningObjectId, learningObjectInstanceId, weblabs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnrollmentRequestMessage)) {
            return false;
        }
        EnrollmentRequestMessage enrollmentRequestMessage = (EnrollmentRequestMessage) other;
        return Intrinsics.areEqual(this.requestId, enrollmentRequestMessage.requestId) && Intrinsics.areEqual(this.locale, enrollmentRequestMessage.locale) && Intrinsics.areEqual(this.driverType, enrollmentRequestMessage.driverType) && Intrinsics.areEqual(this.countryCode, enrollmentRequestMessage.countryCode) && Intrinsics.areEqual(this.learningObjectId, enrollmentRequestMessage.learningObjectId) && Intrinsics.areEqual(this.learningObjectInstanceId, enrollmentRequestMessage.learningObjectInstanceId) && Intrinsics.areEqual(this.weblabs, enrollmentRequestMessage.weblabs);
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getDriverType() {
        return this.driverType;
    }

    public final String getLearningObjectId() {
        return this.learningObjectId;
    }

    public final String getLearningObjectInstanceId() {
        return this.learningObjectInstanceId;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final Weblabs getWeblabs() {
        return this.weblabs;
    }

    public int hashCode() {
        return this.weblabs.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.requestId.hashCode() * 31, 31, this.locale), 31, this.driverType), 31, this.countryCode), 31, this.learningObjectId), 31, this.learningObjectInstanceId);
    }

    public String toString() {
        String str = this.requestId;
        String str2 = this.locale;
        String str3 = this.driverType;
        String str4 = this.countryCode;
        String str5 = this.learningObjectId;
        String str6 = this.learningObjectInstanceId;
        Weblabs weblabs = this.weblabs;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("EnrollmentRequestMessage(requestId=", str, ", locale=", str2, ", driverType=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", countryCode=", str4, ", learningObjectId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", learningObjectInstanceId=", str6, ", weblabs=");
        sbM.append(weblabs);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
