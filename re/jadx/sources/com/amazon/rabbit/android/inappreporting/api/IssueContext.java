package com.amazon.rabbit.android.inappreporting.api;

import a.B$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InAppReportingLauncher.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u000fHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0081\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00101\u001a\u000202HÖ\u0081\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u00064"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/api/IssueContext;", "", "sopId", "", "issueType", "routeId", "stagingArea", "stationId", "transporterId", BaseTexMexInfoProvider.TRANSPORTER_TYPE, "Lcom/amazon/rabbit/android/inappreporting/api/TransporterType;", "cartCodes", "", "scannedBarcode", "entryPoint", "Lcom/amazon/rabbit/android/inappreporting/api/IssueEntryPoint;", "country", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/inappreporting/api/TransporterType;Ljava/util/List;Ljava/lang/String;Lcom/amazon/rabbit/android/inappreporting/api/IssueEntryPoint;Ljava/lang/String;)V", "getSopId", "()Ljava/lang/String;", "getIssueType", "getRouteId", "getStagingArea", "getStationId", "getTransporterId", "getTransporterType", "()Lcom/amazon/rabbit/android/inappreporting/api/TransporterType;", "getCartCodes", "()Ljava/util/List;", "getScannedBarcode", "getEntryPoint", "()Lcom/amazon/rabbit/android/inappreporting/api/IssueEntryPoint;", "getCountry", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidInAppReporting-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IssueContext {
    private final List<String> cartCodes;
    private final String country;
    private final IssueEntryPoint entryPoint;
    private final String issueType;
    private final String routeId;
    private final String scannedBarcode;
    private final String sopId;
    private final String stagingArea;
    private final String stationId;
    private final String transporterId;
    private final TransporterType transporterType;

    public IssueContext(String sopId, String issueType, String routeId, String stagingArea, String stationId, String transporterId, TransporterType transporterType, List<String> cartCodes, String str, IssueEntryPoint entryPoint, String str2) {
        Intrinsics.checkNotNullParameter(sopId, "sopId");
        Intrinsics.checkNotNullParameter(issueType, "issueType");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(stagingArea, "stagingArea");
        Intrinsics.checkNotNullParameter(stationId, "stationId");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(transporterType, "transporterType");
        Intrinsics.checkNotNullParameter(cartCodes, "cartCodes");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        this.sopId = sopId;
        this.issueType = issueType;
        this.routeId = routeId;
        this.stagingArea = stagingArea;
        this.stationId = stationId;
        this.transporterId = transporterId;
        this.transporterType = transporterType;
        this.cartCodes = cartCodes;
        this.scannedBarcode = str;
        this.entryPoint = entryPoint;
        this.country = str2;
    }

    public /* synthetic */ IssueContext(String str, String str2, String str3, String str4, String str5, String str6, TransporterType transporterType, List list, String str7, IssueEntryPoint issueEntryPoint, String str8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, transporterType, list, (i2 & 256) != 0 ? null : str7, (i2 & 512) != 0 ? IssueEntryPoint.SCAN_FAILURE_FIRST : issueEntryPoint, (i2 & 1024) != 0 ? null : str8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IssueContext copy$default(IssueContext issueContext, String str, String str2, String str3, String str4, String str5, String str6, TransporterType transporterType, List list, String str7, IssueEntryPoint issueEntryPoint, String str8, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = issueContext.sopId;
        }
        if ((i2 & 2) != 0) {
            str2 = issueContext.issueType;
        }
        if ((i2 & 4) != 0) {
            str3 = issueContext.routeId;
        }
        if ((i2 & 8) != 0) {
            str4 = issueContext.stagingArea;
        }
        if ((i2 & 16) != 0) {
            str5 = issueContext.stationId;
        }
        if ((i2 & 32) != 0) {
            str6 = issueContext.transporterId;
        }
        if ((i2 & 64) != 0) {
            transporterType = issueContext.transporterType;
        }
        if ((i2 & 128) != 0) {
            list = issueContext.cartCodes;
        }
        if ((i2 & 256) != 0) {
            str7 = issueContext.scannedBarcode;
        }
        if ((i2 & 512) != 0) {
            issueEntryPoint = issueContext.entryPoint;
        }
        if ((i2 & 1024) != 0) {
            str8 = issueContext.country;
        }
        IssueEntryPoint issueEntryPoint2 = issueEntryPoint;
        String str9 = str8;
        List list2 = list;
        String str10 = str7;
        String str11 = str6;
        TransporterType transporterType2 = transporterType;
        String str12 = str5;
        String str13 = str3;
        return issueContext.copy(str, str2, str13, str4, str12, str11, transporterType2, list2, str10, issueEntryPoint2, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSopId() {
        return this.sopId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final IssueEntryPoint getEntryPoint() {
        return this.entryPoint;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIssueType() {
        return this.issueType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRouteId() {
        return this.routeId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStagingArea() {
        return this.stagingArea;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStationId() {
        return this.stationId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TransporterType getTransporterType() {
        return this.transporterType;
    }

    public final List<String> component8() {
        return this.cartCodes;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getScannedBarcode() {
        return this.scannedBarcode;
    }

    public final IssueContext copy(String sopId, String issueType, String routeId, String stagingArea, String stationId, String transporterId, TransporterType transporterType, List<String> cartCodes, String scannedBarcode, IssueEntryPoint entryPoint, String country) {
        Intrinsics.checkNotNullParameter(sopId, "sopId");
        Intrinsics.checkNotNullParameter(issueType, "issueType");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(stagingArea, "stagingArea");
        Intrinsics.checkNotNullParameter(stationId, "stationId");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(transporterType, "transporterType");
        Intrinsics.checkNotNullParameter(cartCodes, "cartCodes");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        return new IssueContext(sopId, issueType, routeId, stagingArea, stationId, transporterId, transporterType, cartCodes, scannedBarcode, entryPoint, country);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IssueContext)) {
            return false;
        }
        IssueContext issueContext = (IssueContext) other;
        return Intrinsics.areEqual(this.sopId, issueContext.sopId) && Intrinsics.areEqual(this.issueType, issueContext.issueType) && Intrinsics.areEqual(this.routeId, issueContext.routeId) && Intrinsics.areEqual(this.stagingArea, issueContext.stagingArea) && Intrinsics.areEqual(this.stationId, issueContext.stationId) && Intrinsics.areEqual(this.transporterId, issueContext.transporterId) && this.transporterType == issueContext.transporterType && Intrinsics.areEqual(this.cartCodes, issueContext.cartCodes) && Intrinsics.areEqual(this.scannedBarcode, issueContext.scannedBarcode) && this.entryPoint == issueContext.entryPoint && Intrinsics.areEqual(this.country, issueContext.country);
    }

    public final List<String> getCartCodes() {
        return this.cartCodes;
    }

    public final String getCountry() {
        return this.country;
    }

    public final IssueEntryPoint getEntryPoint() {
        return this.entryPoint;
    }

    public final String getIssueType() {
        return this.issueType;
    }

    public final String getRouteId() {
        return this.routeId;
    }

    public final String getScannedBarcode() {
        return this.scannedBarcode;
    }

    public final String getSopId() {
        return this.sopId;
    }

    public final String getStagingArea() {
        return this.stagingArea;
    }

    public final String getStationId() {
        return this.stationId;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public final TransporterType getTransporterType() {
        return this.transporterType;
    }

    public int hashCode() {
        int iM = B$$ExternalSyntheticOutline0.m((this.transporterType.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.sopId.hashCode() * 31, 31, this.issueType), 31, this.routeId), 31, this.stagingArea), 31, this.stationId), 31, this.transporterId)) * 31, 31, this.cartCodes);
        String str = this.scannedBarcode;
        int iHashCode = (this.entryPoint.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.country;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.sopId;
        String str2 = this.issueType;
        String str3 = this.routeId;
        String str4 = this.stagingArea;
        String str5 = this.stationId;
        String str6 = this.transporterId;
        TransporterType transporterType = this.transporterType;
        List<String> list = this.cartCodes;
        String str7 = this.scannedBarcode;
        IssueEntryPoint issueEntryPoint = this.entryPoint;
        String str8 = this.country;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("IssueContext(sopId=", str, ", issueType=", str2, ", routeId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", stagingArea=", str4, ", stationId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", transporterId=", str6, ", transporterType=");
        sbM.append(transporterType);
        sbM.append(", cartCodes=");
        sbM.append(list);
        sbM.append(", scannedBarcode=");
        sbM.append(str7);
        sbM.append(", entryPoint=");
        sbM.append(issueEntryPoint);
        sbM.append(", country=");
        return G$$ExternalSyntheticOutline0.m(sbM, str8, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
