package com.amazon.lastmile.error.reporting.api;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserSessionService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/amazon/lastmile/error/reporting/api/UserSession;", "", "directId", "", "marketPlaceId", "country", "deviceId", "appInstanceId", "isOnDuty", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getDirectId", "()Ljava/lang/String;", "getMarketPlaceId", "getCountry", "getDeviceId", "getAppInstanceId", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UserSession {
    private final String appInstanceId;
    private final String country;
    private final String deviceId;
    private final String directId;
    private final boolean isOnDuty;
    private final String marketPlaceId;

    public UserSession(String directId, String marketPlaceId, String country, String deviceId, String appInstanceId, boolean z2) {
        Intrinsics.checkNotNullParameter(directId, "directId");
        Intrinsics.checkNotNullParameter(marketPlaceId, "marketPlaceId");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(appInstanceId, "appInstanceId");
        this.directId = directId;
        this.marketPlaceId = marketPlaceId;
        this.country = country;
        this.deviceId = deviceId;
        this.appInstanceId = appInstanceId;
        this.isOnDuty = z2;
    }

    public static /* synthetic */ UserSession copy$default(UserSession userSession, String str, String str2, String str3, String str4, String str5, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = userSession.directId;
        }
        if ((i2 & 2) != 0) {
            str2 = userSession.marketPlaceId;
        }
        if ((i2 & 4) != 0) {
            str3 = userSession.country;
        }
        if ((i2 & 8) != 0) {
            str4 = userSession.deviceId;
        }
        if ((i2 & 16) != 0) {
            str5 = userSession.appInstanceId;
        }
        if ((i2 & 32) != 0) {
            z2 = userSession.isOnDuty;
        }
        String str6 = str5;
        boolean z3 = z2;
        return userSession.copy(str, str2, str3, str4, str6, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDirectId() {
        return this.directId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMarketPlaceId() {
        return this.marketPlaceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAppInstanceId() {
        return this.appInstanceId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsOnDuty() {
        return this.isOnDuty;
    }

    public final UserSession copy(String directId, String marketPlaceId, String country, String deviceId, String appInstanceId, boolean isOnDuty) {
        Intrinsics.checkNotNullParameter(directId, "directId");
        Intrinsics.checkNotNullParameter(marketPlaceId, "marketPlaceId");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(appInstanceId, "appInstanceId");
        return new UserSession(directId, marketPlaceId, country, deviceId, appInstanceId, isOnDuty);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserSession)) {
            return false;
        }
        UserSession userSession = (UserSession) other;
        return Intrinsics.areEqual(this.directId, userSession.directId) && Intrinsics.areEqual(this.marketPlaceId, userSession.marketPlaceId) && Intrinsics.areEqual(this.country, userSession.country) && Intrinsics.areEqual(this.deviceId, userSession.deviceId) && Intrinsics.areEqual(this.appInstanceId, userSession.appInstanceId) && this.isOnDuty == userSession.isOnDuty;
    }

    public final String getAppInstanceId() {
        return this.appInstanceId;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDirectId() {
        return this.directId;
    }

    public final String getMarketPlaceId() {
        return this.marketPlaceId;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isOnDuty) + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.directId.hashCode() * 31, 31, this.marketPlaceId), 31, this.country), 31, this.deviceId), 31, this.appInstanceId);
    }

    public final boolean isOnDuty() {
        return this.isOnDuty;
    }

    public String toString() {
        String str = this.directId;
        String str2 = this.marketPlaceId;
        String str3 = this.country;
        String str4 = this.deviceId;
        String str5 = this.appInstanceId;
        boolean z2 = this.isOnDuty;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("UserSession(directId=", str, ", marketPlaceId=", str2, ", country=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", deviceId=", str4, ", appInstanceId=");
        return AnimatedContentKt$$ExternalSyntheticOutline0.m(str5, ", isOnDuty=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM, z2);
    }
}
