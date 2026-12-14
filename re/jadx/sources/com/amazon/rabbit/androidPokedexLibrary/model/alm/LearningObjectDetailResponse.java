package com.amazon.rabbit.androidPokedexLibrary.model.alm;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearningObjectDetailResponse.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObjectDetailResponse;", "", "driverType", "", "countryCode", "locale", "learningObjectDetail", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObjectDetail;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObjectDetail;)V", "getDriverType", "()Ljava/lang/String;", "getCountryCode", "getLocale", "getLearningObjectDetail", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObjectDetail;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LearningObjectDetailResponse {
    private final String countryCode;
    private final String driverType;
    private final LearningObjectDetail learningObjectDetail;
    private final String locale;

    public LearningObjectDetailResponse(String driverType, String countryCode, String locale, LearningObjectDetail learningObjectDetail) {
        Intrinsics.checkNotNullParameter(driverType, "driverType");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(learningObjectDetail, "learningObjectDetail");
        this.driverType = driverType;
        this.countryCode = countryCode;
        this.locale = locale;
        this.learningObjectDetail = learningObjectDetail;
    }

    public static /* synthetic */ LearningObjectDetailResponse copy$default(LearningObjectDetailResponse learningObjectDetailResponse, String str, String str2, String str3, LearningObjectDetail learningObjectDetail, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = learningObjectDetailResponse.driverType;
        }
        if ((i2 & 2) != 0) {
            str2 = learningObjectDetailResponse.countryCode;
        }
        if ((i2 & 4) != 0) {
            str3 = learningObjectDetailResponse.locale;
        }
        if ((i2 & 8) != 0) {
            learningObjectDetail = learningObjectDetailResponse.learningObjectDetail;
        }
        return learningObjectDetailResponse.copy(str, str2, str3, learningObjectDetail);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDriverType() {
        return this.driverType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LearningObjectDetail getLearningObjectDetail() {
        return this.learningObjectDetail;
    }

    public final LearningObjectDetailResponse copy(String driverType, String countryCode, String locale, LearningObjectDetail learningObjectDetail) {
        Intrinsics.checkNotNullParameter(driverType, "driverType");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(learningObjectDetail, "learningObjectDetail");
        return new LearningObjectDetailResponse(driverType, countryCode, locale, learningObjectDetail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearningObjectDetailResponse)) {
            return false;
        }
        LearningObjectDetailResponse learningObjectDetailResponse = (LearningObjectDetailResponse) other;
        return Intrinsics.areEqual(this.driverType, learningObjectDetailResponse.driverType) && Intrinsics.areEqual(this.countryCode, learningObjectDetailResponse.countryCode) && Intrinsics.areEqual(this.locale, learningObjectDetailResponse.locale) && Intrinsics.areEqual(this.learningObjectDetail, learningObjectDetailResponse.learningObjectDetail);
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getDriverType() {
        return this.driverType;
    }

    public final LearningObjectDetail getLearningObjectDetail() {
        return this.learningObjectDetail;
    }

    public final String getLocale() {
        return this.locale;
    }

    public int hashCode() {
        return this.learningObjectDetail.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.driverType.hashCode() * 31, 31, this.countryCode), 31, this.locale);
    }

    public String toString() {
        String str = this.driverType;
        String str2 = this.countryCode;
        String str3 = this.locale;
        LearningObjectDetail learningObjectDetail = this.learningObjectDetail;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("LearningObjectDetailResponse(driverType=", str, ", countryCode=", str2, ", locale=");
        sbM.append(str3);
        sbM.append(", learningObjectDetail=");
        sbM.append(learningObjectDetail);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
