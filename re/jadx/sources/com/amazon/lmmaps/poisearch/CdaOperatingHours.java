package com.amazon.lmmaps.poisearch;

import a.G$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.pickup.fsm.FSMConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CdaService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/lmmaps/poisearch/CdaOperatingHours;", "", FeedbackDaoConstants.COL_OPERATING_HOURS_DAY, "", FSMConstants.SNOW_APP_HOST, "close", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDay", "()Ljava/lang/String;", "getOpen", "getClose", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CdaOperatingHours {
    private final String close;
    private final String day;
    private final String open;

    public CdaOperatingHours() {
        this(null, null, null, 7, null);
    }

    public CdaOperatingHours(String str, String str2, String str3) {
        this.day = str;
        this.open = str2;
        this.close = str3;
    }

    public /* synthetic */ CdaOperatingHours(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ CdaOperatingHours copy$default(CdaOperatingHours cdaOperatingHours, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cdaOperatingHours.day;
        }
        if ((i2 & 2) != 0) {
            str2 = cdaOperatingHours.open;
        }
        if ((i2 & 4) != 0) {
            str3 = cdaOperatingHours.close;
        }
        return cdaOperatingHours.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDay() {
        return this.day;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOpen() {
        return this.open;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getClose() {
        return this.close;
    }

    public final CdaOperatingHours copy(String day, String open, String close) {
        return new CdaOperatingHours(day, open, close);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CdaOperatingHours)) {
            return false;
        }
        CdaOperatingHours cdaOperatingHours = (CdaOperatingHours) other;
        return Intrinsics.areEqual(this.day, cdaOperatingHours.day) && Intrinsics.areEqual(this.open, cdaOperatingHours.open) && Intrinsics.areEqual(this.close, cdaOperatingHours.close);
    }

    public final String getClose() {
        return this.close;
    }

    public final String getDay() {
        return this.day;
    }

    public final String getOpen() {
        return this.open;
    }

    public int hashCode() {
        String str = this.day;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.open;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.close;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.day;
        String str2 = this.open;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("CdaOperatingHours(day=", str, ", open=", str2, ", close="), this.close, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
