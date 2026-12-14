package com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow;

import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.androidPokedexLibrary.model.alm.Weblabs;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchAndShowContract.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/FetchAndShowInfo;", "", "transporterId", "", "domain", "transporterName", BaseTexMexInfoProvider.TRANSPORTER_TYPE, "weblabs", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Weblabs;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Weblabs;)V", "getTransporterId", "()Ljava/lang/String;", "getDomain", "getTransporterName", "getTransporterType", "getWeblabs", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Weblabs;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FetchAndShowInfo {
    private final String domain;
    private final String transporterId;
    private final String transporterName;
    private final String transporterType;
    private final Weblabs weblabs;

    public FetchAndShowInfo(String str, String str2, String str3, String str4, Weblabs weblabs) {
        Intrinsics.checkNotNullParameter(weblabs, "weblabs");
        this.transporterId = str;
        this.domain = str2;
        this.transporterName = str3;
        this.transporterType = str4;
        this.weblabs = weblabs;
    }

    public /* synthetic */ FetchAndShowInfo(String str, String str2, String str3, String str4, Weblabs weblabs, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, weblabs);
    }

    public static /* synthetic */ FetchAndShowInfo copy$default(FetchAndShowInfo fetchAndShowInfo, String str, String str2, String str3, String str4, Weblabs weblabs, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = fetchAndShowInfo.transporterId;
        }
        if ((i2 & 2) != 0) {
            str2 = fetchAndShowInfo.domain;
        }
        if ((i2 & 4) != 0) {
            str3 = fetchAndShowInfo.transporterName;
        }
        if ((i2 & 8) != 0) {
            str4 = fetchAndShowInfo.transporterType;
        }
        if ((i2 & 16) != 0) {
            weblabs = fetchAndShowInfo.weblabs;
        }
        Weblabs weblabs2 = weblabs;
        String str5 = str3;
        return fetchAndShowInfo.copy(str, str2, str5, str4, weblabs2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTransporterName() {
        return this.transporterName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTransporterType() {
        return this.transporterType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Weblabs getWeblabs() {
        return this.weblabs;
    }

    public final FetchAndShowInfo copy(String transporterId, String domain, String transporterName, String transporterType, Weblabs weblabs) {
        Intrinsics.checkNotNullParameter(weblabs, "weblabs");
        return new FetchAndShowInfo(transporterId, domain, transporterName, transporterType, weblabs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchAndShowInfo)) {
            return false;
        }
        FetchAndShowInfo fetchAndShowInfo = (FetchAndShowInfo) other;
        return Intrinsics.areEqual(this.transporterId, fetchAndShowInfo.transporterId) && Intrinsics.areEqual(this.domain, fetchAndShowInfo.domain) && Intrinsics.areEqual(this.transporterName, fetchAndShowInfo.transporterName) && Intrinsics.areEqual(this.transporterType, fetchAndShowInfo.transporterType) && Intrinsics.areEqual(this.weblabs, fetchAndShowInfo.weblabs);
    }

    public final String getDomain() {
        return this.domain;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public final String getTransporterName() {
        return this.transporterName;
    }

    public final String getTransporterType() {
        return this.transporterType;
    }

    public final Weblabs getWeblabs() {
        return this.weblabs;
    }

    public int hashCode() {
        String str = this.transporterId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.domain;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.transporterName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.transporterType;
        return this.weblabs.hashCode() + ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.transporterId;
        String str2 = this.domain;
        String str3 = this.transporterName;
        String str4 = this.transporterType;
        Weblabs weblabs = this.weblabs;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("FetchAndShowInfo(transporterId=", str, ", domain=", str2, ", transporterName=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", transporterType=", str4, ", weblabs=");
        sbM.append(weblabs);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
