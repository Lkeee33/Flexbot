package com.amazon.lmmaps.poisearch;

import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CdaService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/amazon/lmmaps/poisearch/CdaEvCharger;", "", "chargerId", "", "connectorType", "maxChargeSpeedKw", "", "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)V", "getChargerId", "()Ljava/lang/String;", "getConnectorType", "getMaxChargeSpeedKw", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getStatus", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)Lcom/amazon/lmmaps/poisearch/CdaEvCharger;", "equals", "", "other", "hashCode", "", "toString", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CdaEvCharger {
    private final String chargerId;
    private final String connectorType;
    private final Double maxChargeSpeedKw;
    private final String status;

    public CdaEvCharger() {
        this(null, null, null, null, 15, null);
    }

    public CdaEvCharger(String str, String str2, Double d2, String str3) {
        this.chargerId = str;
        this.connectorType = str2;
        this.maxChargeSpeedKw = d2;
        this.status = str3;
    }

    public /* synthetic */ CdaEvCharger(String str, String str2, Double d2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : d2, (i2 & 8) != 0 ? null : str3);
    }

    public static /* synthetic */ CdaEvCharger copy$default(CdaEvCharger cdaEvCharger, String str, String str2, Double d2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cdaEvCharger.chargerId;
        }
        if ((i2 & 2) != 0) {
            str2 = cdaEvCharger.connectorType;
        }
        if ((i2 & 4) != 0) {
            d2 = cdaEvCharger.maxChargeSpeedKw;
        }
        if ((i2 & 8) != 0) {
            str3 = cdaEvCharger.status;
        }
        return cdaEvCharger.copy(str, str2, d2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChargerId() {
        return this.chargerId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConnectorType() {
        return this.connectorType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getMaxChargeSpeedKw() {
        return this.maxChargeSpeedKw;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final CdaEvCharger copy(String chargerId, String connectorType, Double maxChargeSpeedKw, String status) {
        return new CdaEvCharger(chargerId, connectorType, maxChargeSpeedKw, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CdaEvCharger)) {
            return false;
        }
        CdaEvCharger cdaEvCharger = (CdaEvCharger) other;
        return Intrinsics.areEqual(this.chargerId, cdaEvCharger.chargerId) && Intrinsics.areEqual(this.connectorType, cdaEvCharger.connectorType) && Intrinsics.areEqual((Object) this.maxChargeSpeedKw, (Object) cdaEvCharger.maxChargeSpeedKw) && Intrinsics.areEqual(this.status, cdaEvCharger.status);
    }

    public final String getChargerId() {
        return this.chargerId;
    }

    public final String getConnectorType() {
        return this.connectorType;
    }

    public final Double getMaxChargeSpeedKw() {
        return this.maxChargeSpeedKw;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.chargerId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.connectorType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d2 = this.maxChargeSpeedKw;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str3 = this.status;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.chargerId;
        String str2 = this.connectorType;
        Double d2 = this.maxChargeSpeedKw;
        String str3 = this.status;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("CdaEvCharger(chargerId=", str, ", connectorType=", str2, ", maxChargeSpeedKw=");
        sbM.append(d2);
        sbM.append(", status=");
        sbM.append(str3);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
