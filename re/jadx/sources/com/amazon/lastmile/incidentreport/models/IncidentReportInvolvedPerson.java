package com.amazon.lastmile.incidentreport.models;

import a.G$$ExternalSyntheticOutline0;
import androidx.autofill.HintConstants;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.datatransport.runtime.TransportImpl$$ExternalSyntheticLambda0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.Uuid;
import kotlin.uuid.UuidKt__UuidKt;

/* JADX INFO: compiled from: IncidentReportInvolvedPerson.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JH\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/amazon/lastmile/incidentreport/models/IncidentReportInvolvedPerson;", "", "uuid", "", "name", "countryCode", "", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "otherInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getUuid", "()Ljava/lang/String;", "getName", "getCountryCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPhoneNumber", "getOtherInfo", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/lastmile/incidentreport/models/IncidentReportInvolvedPerson;", "equals", "", "other", "hashCode", "toString", "incident-report-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IncidentReportInvolvedPerson {
    public static final int $stable = 0;
    private final Integer countryCode;
    private final String name;
    private final String otherInfo;
    private final String phoneNumber;
    private final String uuid;

    public IncidentReportInvolvedPerson() {
        this(null, null, null, null, null, 31, null);
    }

    public IncidentReportInvolvedPerson(String uuid, String str, Integer num, String str2, String str3) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.uuid = uuid;
        this.name = str;
        this.countryCode = num;
        this.phoneNumber = str2;
        this.otherInfo = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IncidentReportInvolvedPerson(String str, String str2, Integer num, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            Uuid.INSTANCE.getClass();
            str = UuidKt__UuidKt.secureRandomUuid().toString();
        }
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4);
    }

    public static /* synthetic */ IncidentReportInvolvedPerson copy$default(IncidentReportInvolvedPerson incidentReportInvolvedPerson, String str, String str2, Integer num, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = incidentReportInvolvedPerson.uuid;
        }
        if ((i2 & 2) != 0) {
            str2 = incidentReportInvolvedPerson.name;
        }
        if ((i2 & 4) != 0) {
            num = incidentReportInvolvedPerson.countryCode;
        }
        if ((i2 & 8) != 0) {
            str3 = incidentReportInvolvedPerson.phoneNumber;
        }
        if ((i2 & 16) != 0) {
            str4 = incidentReportInvolvedPerson.otherInfo;
        }
        String str5 = str4;
        Integer num2 = num;
        return incidentReportInvolvedPerson.copy(str, str2, num2, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOtherInfo() {
        return this.otherInfo;
    }

    public final IncidentReportInvolvedPerson copy(String uuid, String name, Integer countryCode, String phoneNumber, String otherInfo) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return new IncidentReportInvolvedPerson(uuid, name, countryCode, phoneNumber, otherInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IncidentReportInvolvedPerson)) {
            return false;
        }
        IncidentReportInvolvedPerson incidentReportInvolvedPerson = (IncidentReportInvolvedPerson) other;
        return Intrinsics.areEqual(this.uuid, incidentReportInvolvedPerson.uuid) && Intrinsics.areEqual(this.name, incidentReportInvolvedPerson.name) && Intrinsics.areEqual(this.countryCode, incidentReportInvolvedPerson.countryCode) && Intrinsics.areEqual(this.phoneNumber, incidentReportInvolvedPerson.phoneNumber) && Intrinsics.areEqual(this.otherInfo, incidentReportInvolvedPerson.otherInfo);
    }

    public final Integer getCountryCode() {
        return this.countryCode;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOtherInfo() {
        return this.otherInfo;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        int iHashCode = this.uuid.hashCode() * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.countryCode;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.phoneNumber;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.otherInfo;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.uuid;
        String str2 = this.name;
        Integer num = this.countryCode;
        String str3 = this.phoneNumber;
        String str4 = this.otherInfo;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("IncidentReportInvolvedPerson(uuid=", str, ", name=", str2, ", countryCode=");
        TransportImpl$$ExternalSyntheticLambda0.m(num, ", phoneNumber=", str3, ", otherInfo=", sbM);
        return G$$ExternalSyntheticOutline0.m(sbM, str4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
