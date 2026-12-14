package com.amazon.rabbit.androidPokedexLibrary.statemachine;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.androidPokedexLibrary.model.alm.Weblabs;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearningPortalSession.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/LearningPortalSession;", "", "locale", "", "driverType", "countryCode", "weblabs", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Weblabs;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Weblabs;)V", "getLocale", "()Ljava/lang/String;", "getDriverType", "getCountryCode", "getWeblabs", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Weblabs;", "isDP", "", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LearningPortalSession {
    private final String countryCode;
    private final String driverType;
    private final String locale;
    private final Weblabs weblabs;

    public LearningPortalSession(String locale, String driverType, String countryCode, Weblabs weblabs) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(driverType, "driverType");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(weblabs, "weblabs");
        this.locale = locale;
        this.driverType = driverType;
        this.countryCode = countryCode;
        this.weblabs = weblabs;
    }

    public static /* synthetic */ LearningPortalSession copy$default(LearningPortalSession learningPortalSession, String str, String str2, String str3, Weblabs weblabs, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = learningPortalSession.locale;
        }
        if ((i2 & 2) != 0) {
            str2 = learningPortalSession.driverType;
        }
        if ((i2 & 4) != 0) {
            str3 = learningPortalSession.countryCode;
        }
        if ((i2 & 8) != 0) {
            weblabs = learningPortalSession.weblabs;
        }
        return learningPortalSession.copy(str, str2, str3, weblabs);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDriverType() {
        return this.driverType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Weblabs getWeblabs() {
        return this.weblabs;
    }

    public final LearningPortalSession copy(String locale, String driverType, String countryCode, Weblabs weblabs) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(driverType, "driverType");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(weblabs, "weblabs");
        return new LearningPortalSession(locale, driverType, countryCode, weblabs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearningPortalSession)) {
            return false;
        }
        LearningPortalSession learningPortalSession = (LearningPortalSession) other;
        return Intrinsics.areEqual(this.locale, learningPortalSession.locale) && Intrinsics.areEqual(this.driverType, learningPortalSession.driverType) && Intrinsics.areEqual(this.countryCode, learningPortalSession.countryCode) && Intrinsics.areEqual(this.weblabs, learningPortalSession.weblabs);
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getDriverType() {
        return this.driverType;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final Weblabs getWeblabs() {
        return this.weblabs;
    }

    public int hashCode() {
        return this.weblabs.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.locale.hashCode() * 31, 31, this.driverType), 31, this.countryCode);
    }

    public final boolean isDP() {
        String upperCase = this.driverType.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return Intrinsics.areEqual(upperCase, "DP");
    }

    public String toString() {
        String str = this.locale;
        String str2 = this.driverType;
        String str3 = this.countryCode;
        Weblabs weblabs = this.weblabs;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("LearningPortalSession(locale=", str, ", driverType=", str2, ", countryCode=");
        sbM.append(str3);
        sbM.append(", weblabs=");
        sbM.append(weblabs);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
