package com.amazon.rabbit.returns.business.endofroutesummary;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EndOfRouteSummaryInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/StationInformation;", "", EzetapConstants.CODE, "", "awayDistance", "awayTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "getAwayDistance", "setAwayDistance", "getAwayTime", "setAwayTime", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StationInformation {
    private String awayDistance;
    private String awayTime;
    private String code;

    public StationInformation() {
        this(null, null, null, 7, null);
    }

    public StationInformation(String code, String awayDistance, String awayTime) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(awayDistance, "awayDistance");
        Intrinsics.checkNotNullParameter(awayTime, "awayTime");
        this.code = code;
        this.awayDistance = awayDistance;
        this.awayTime = awayTime;
    }

    public /* synthetic */ StationInformation(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3);
    }

    public static /* synthetic */ StationInformation copy$default(StationInformation stationInformation, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stationInformation.code;
        }
        if ((i2 & 2) != 0) {
            str2 = stationInformation.awayDistance;
        }
        if ((i2 & 4) != 0) {
            str3 = stationInformation.awayTime;
        }
        return stationInformation.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAwayDistance() {
        return this.awayDistance;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAwayTime() {
        return this.awayTime;
    }

    public final StationInformation copy(String code, String awayDistance, String awayTime) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(awayDistance, "awayDistance");
        Intrinsics.checkNotNullParameter(awayTime, "awayTime");
        return new StationInformation(code, awayDistance, awayTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StationInformation)) {
            return false;
        }
        StationInformation stationInformation = (StationInformation) other;
        return Intrinsics.areEqual(this.code, stationInformation.code) && Intrinsics.areEqual(this.awayDistance, stationInformation.awayDistance) && Intrinsics.areEqual(this.awayTime, stationInformation.awayTime);
    }

    public final String getAwayDistance() {
        return this.awayDistance;
    }

    public final String getAwayTime() {
        return this.awayTime;
    }

    public final String getCode() {
        return this.code;
    }

    public int hashCode() {
        return this.awayTime.hashCode() + c$$ExternalSyntheticOutline0.m(this.code.hashCode() * 31, 31, this.awayDistance);
    }

    public final void setAwayDistance(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.awayDistance = str;
    }

    public final void setAwayTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.awayTime = str;
    }

    public final void setCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.code = str;
    }

    public String toString() {
        String str = this.code;
        String str2 = this.awayDistance;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("StationInformation(code=", str, ", awayDistance=", str2, ", awayTime="), this.awayTime, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
