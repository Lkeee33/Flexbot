package com.amazon.rabbit.androidPokedexLibrary.model.alm;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.preparedeeplink.PrepareDeepLinkTaskHandlerInteractor;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearningObjectRequestMessage.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObjectRequestMessage;", "", "requestId", "", "locale", "driverType", "countryCode", PrepareDeepLinkTaskHandlerInteractor.LEARNING_OBJECT_FIELD_LEARNING_OBJECT_ID, "weblabs", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Weblabs;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Weblabs;)V", "getRequestId", "()Ljava/lang/String;", "getLocale", "getDriverType", "getCountryCode", "getLearningObjectId", "getWeblabs", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Weblabs;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LearningObjectRequestMessage {
    private final String countryCode;
    private final String driverType;
    private final String learningObjectId;
    private final String locale;
    private final String requestId;
    private final Weblabs weblabs;

    public LearningObjectRequestMessage(String requestId, String locale, String driverType, String countryCode, String learningObjectId, Weblabs weblabs) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(driverType, "driverType");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(learningObjectId, "learningObjectId");
        Intrinsics.checkNotNullParameter(weblabs, "weblabs");
        this.requestId = requestId;
        this.locale = locale;
        this.driverType = driverType;
        this.countryCode = countryCode;
        this.learningObjectId = learningObjectId;
        this.weblabs = weblabs;
    }

    public static /* synthetic */ LearningObjectRequestMessage copy$default(LearningObjectRequestMessage learningObjectRequestMessage, String str, String str2, String str3, String str4, String str5, Weblabs weblabs, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = learningObjectRequestMessage.requestId;
        }
        if ((i2 & 2) != 0) {
            str2 = learningObjectRequestMessage.locale;
        }
        if ((i2 & 4) != 0) {
            str3 = learningObjectRequestMessage.driverType;
        }
        if ((i2 & 8) != 0) {
            str4 = learningObjectRequestMessage.countryCode;
        }
        if ((i2 & 16) != 0) {
            str5 = learningObjectRequestMessage.learningObjectId;
        }
        if ((i2 & 32) != 0) {
            weblabs = learningObjectRequestMessage.weblabs;
        }
        String str6 = str5;
        Weblabs weblabs2 = weblabs;
        return learningObjectRequestMessage.copy(str, str2, str3, str4, str6, weblabs2);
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
    public final Weblabs getWeblabs() {
        return this.weblabs;
    }

    public final LearningObjectRequestMessage copy(String requestId, String locale, String driverType, String countryCode, String learningObjectId, Weblabs weblabs) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(driverType, "driverType");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(learningObjectId, "learningObjectId");
        Intrinsics.checkNotNullParameter(weblabs, "weblabs");
        return new LearningObjectRequestMessage(requestId, locale, driverType, countryCode, learningObjectId, weblabs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearningObjectRequestMessage)) {
            return false;
        }
        LearningObjectRequestMessage learningObjectRequestMessage = (LearningObjectRequestMessage) other;
        return Intrinsics.areEqual(this.requestId, learningObjectRequestMessage.requestId) && Intrinsics.areEqual(this.locale, learningObjectRequestMessage.locale) && Intrinsics.areEqual(this.driverType, learningObjectRequestMessage.driverType) && Intrinsics.areEqual(this.countryCode, learningObjectRequestMessage.countryCode) && Intrinsics.areEqual(this.learningObjectId, learningObjectRequestMessage.learningObjectId) && Intrinsics.areEqual(this.weblabs, learningObjectRequestMessage.weblabs);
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
        return this.weblabs.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.requestId.hashCode() * 31, 31, this.locale), 31, this.driverType), 31, this.countryCode), 31, this.learningObjectId);
    }

    public String toString() {
        String str = this.requestId;
        String str2 = this.locale;
        String str3 = this.driverType;
        String str4 = this.countryCode;
        String str5 = this.learningObjectId;
        Weblabs weblabs = this.weblabs;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("LearningObjectRequestMessage(requestId=", str, ", locale=", str2, ", driverType=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", countryCode=", str4, ", learningObjectId=");
        sbM.append(str5);
        sbM.append(", weblabs=");
        sbM.append(weblabs);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
