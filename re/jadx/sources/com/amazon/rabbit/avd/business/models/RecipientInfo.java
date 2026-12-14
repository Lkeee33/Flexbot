package com.amazon.rabbit.avd.business.models;

import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.datatransport.runtime.TransportImpl$$ExternalSyntheticLambda0;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecipientInfo.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b'\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\"Jb\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010.J\u0014\u0010/\u001a\u00020\f2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00101\u001a\u00020\u0007HÖ\u0081\u0004J\n\u00102\u001a\u00020\u0005HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u0016R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b\u000b\u0010\"\"\u0004\b#\u0010$¨\u00063"}, d2 = {"Lcom/amazon/rabbit/avd/business/models/RecipientInfo;", "", "dob", "Ljava/util/Date;", "name", "", "yearsAboveRequiredAge", "", "idNumber", "documentType", "selectedDocumentType", "isIdExpired", "", "<init>", "(Ljava/util/Date;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getDob", "()Ljava/util/Date;", "setDob", "(Ljava/util/Date;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getYearsAboveRequiredAge", "()Ljava/lang/Integer;", "setYearsAboveRequiredAge", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getIdNumber", "setIdNumber", "getDocumentType", "setDocumentType", "getSelectedDocumentType", "setSelectedDocumentType", "()Ljava/lang/Boolean;", "setIdExpired", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/util/Date;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/amazon/rabbit/avd/business/models/RecipientInfo;", "equals", "other", "hashCode", "toString", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RecipientInfo {
    private Date dob;
    private String documentType;
    private String idNumber;
    private Boolean isIdExpired;
    private String name;
    private String selectedDocumentType;
    private Integer yearsAboveRequiredAge;

    public RecipientInfo() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public RecipientInfo(Date date, String str, Integer num, String str2, String str3, String str4, Boolean bool) {
        this.dob = date;
        this.name = str;
        this.yearsAboveRequiredAge = num;
        this.idNumber = str2;
        this.documentType = str3;
        this.selectedDocumentType = str4;
        this.isIdExpired = bool;
    }

    public /* synthetic */ RecipientInfo(Date date, String str, Integer num, String str2, String str3, String str4, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : date, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? null : bool);
    }

    public static /* synthetic */ RecipientInfo copy$default(RecipientInfo recipientInfo, Date date, String str, Integer num, String str2, String str3, String str4, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            date = recipientInfo.dob;
        }
        if ((i2 & 2) != 0) {
            str = recipientInfo.name;
        }
        if ((i2 & 4) != 0) {
            num = recipientInfo.yearsAboveRequiredAge;
        }
        if ((i2 & 8) != 0) {
            str2 = recipientInfo.idNumber;
        }
        if ((i2 & 16) != 0) {
            str3 = recipientInfo.documentType;
        }
        if ((i2 & 32) != 0) {
            str4 = recipientInfo.selectedDocumentType;
        }
        if ((i2 & 64) != 0) {
            bool = recipientInfo.isIdExpired;
        }
        String str5 = str4;
        Boolean bool2 = bool;
        String str6 = str3;
        Integer num2 = num;
        return recipientInfo.copy(date, str, num2, str2, str6, str5, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Date getDob() {
        return this.dob;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getYearsAboveRequiredAge() {
        return this.yearsAboveRequiredAge;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIdNumber() {
        return this.idNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDocumentType() {
        return this.documentType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSelectedDocumentType() {
        return this.selectedDocumentType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsIdExpired() {
        return this.isIdExpired;
    }

    public final RecipientInfo copy(Date dob, String name, Integer yearsAboveRequiredAge, String idNumber, String documentType, String selectedDocumentType, Boolean isIdExpired) {
        return new RecipientInfo(dob, name, yearsAboveRequiredAge, idNumber, documentType, selectedDocumentType, isIdExpired);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecipientInfo)) {
            return false;
        }
        RecipientInfo recipientInfo = (RecipientInfo) other;
        return Intrinsics.areEqual(this.dob, recipientInfo.dob) && Intrinsics.areEqual(this.name, recipientInfo.name) && Intrinsics.areEqual(this.yearsAboveRequiredAge, recipientInfo.yearsAboveRequiredAge) && Intrinsics.areEqual(this.idNumber, recipientInfo.idNumber) && Intrinsics.areEqual(this.documentType, recipientInfo.documentType) && Intrinsics.areEqual(this.selectedDocumentType, recipientInfo.selectedDocumentType) && Intrinsics.areEqual(this.isIdExpired, recipientInfo.isIdExpired);
    }

    public final Date getDob() {
        return this.dob;
    }

    public final String getDocumentType() {
        return this.documentType;
    }

    public final String getIdNumber() {
        return this.idNumber;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSelectedDocumentType() {
        return this.selectedDocumentType;
    }

    public final Integer getYearsAboveRequiredAge() {
        return this.yearsAboveRequiredAge;
    }

    public int hashCode() {
        Date date = this.dob;
        int iHashCode = (date == null ? 0 : date.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.yearsAboveRequiredAge;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.idNumber;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.documentType;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.selectedDocumentType;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.isIdExpired;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isIdExpired() {
        return this.isIdExpired;
    }

    public final void setDob(Date date) {
        this.dob = date;
    }

    public final void setDocumentType(String str) {
        this.documentType = str;
    }

    public final void setIdExpired(Boolean bool) {
        this.isIdExpired = bool;
    }

    public final void setIdNumber(String str) {
        this.idNumber = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setSelectedDocumentType(String str) {
        this.selectedDocumentType = str;
    }

    public final void setYearsAboveRequiredAge(Integer num) {
        this.yearsAboveRequiredAge = num;
    }

    public String toString() {
        Date date = this.dob;
        String str = this.name;
        Integer num = this.yearsAboveRequiredAge;
        String str2 = this.idNumber;
        String str3 = this.documentType;
        String str4 = this.selectedDocumentType;
        Boolean bool = this.isIdExpired;
        StringBuilder sb = new StringBuilder("RecipientInfo(dob=");
        sb.append(date);
        sb.append(", name=");
        sb.append(str);
        sb.append(", yearsAboveRequiredAge=");
        TransportImpl$$ExternalSyntheticLambda0.m(num, ", idNumber=", str2, ", documentType=", sb);
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str3, ", selectedDocumentType=", str4, ", isIdExpired=");
        return IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(sb, bool, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
