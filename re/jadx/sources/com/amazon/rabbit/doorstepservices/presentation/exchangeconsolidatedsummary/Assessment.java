package com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummary;

import com.amazon.fips.QuestionStatus;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeConsolidatedSummaryContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003JA\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/Assessment;", "", "name", "", "status", "Lcom/amazon/fips/QuestionStatus;", "id", "response", "declarationStatus", "<init>", "(Ljava/lang/String;Lcom/amazon/fips/QuestionStatus;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/fips/QuestionStatus;)V", "getName", "()Ljava/lang/String;", "getStatus", "()Lcom/amazon/fips/QuestionStatus;", "getId", "getResponse", "getDeclarationStatus", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Assessment {
    private final QuestionStatus declarationStatus;
    private final String id;
    private final String name;
    private final String response;
    private final QuestionStatus status;

    public Assessment(String name, QuestionStatus status, String str, String str2, QuestionStatus questionStatus) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(status, "status");
        this.name = name;
        this.status = status;
        this.id = str;
        this.response = str2;
        this.declarationStatus = questionStatus;
    }

    public /* synthetic */ Assessment(String str, QuestionStatus questionStatus, String str2, String str3, QuestionStatus questionStatus2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, questionStatus, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : questionStatus2);
    }

    public static /* synthetic */ Assessment copy$default(Assessment assessment, String str, QuestionStatus questionStatus, String str2, String str3, QuestionStatus questionStatus2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = assessment.name;
        }
        if ((i2 & 2) != 0) {
            questionStatus = assessment.status;
        }
        if ((i2 & 4) != 0) {
            str2 = assessment.id;
        }
        if ((i2 & 8) != 0) {
            str3 = assessment.response;
        }
        if ((i2 & 16) != 0) {
            questionStatus2 = assessment.declarationStatus;
        }
        QuestionStatus questionStatus3 = questionStatus2;
        String str4 = str2;
        return assessment.copy(str, questionStatus, str4, str3, questionStatus3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final QuestionStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final QuestionStatus getDeclarationStatus() {
        return this.declarationStatus;
    }

    public final Assessment copy(String name, QuestionStatus status, String id, String response, QuestionStatus declarationStatus) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(status, "status");
        return new Assessment(name, status, id, response, declarationStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Assessment)) {
            return false;
        }
        Assessment assessment = (Assessment) other;
        return Intrinsics.areEqual(this.name, assessment.name) && this.status == assessment.status && Intrinsics.areEqual(this.id, assessment.id) && Intrinsics.areEqual(this.response, assessment.response) && this.declarationStatus == assessment.declarationStatus;
    }

    public final QuestionStatus getDeclarationStatus() {
        return this.declarationStatus;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getResponse() {
        return this.response;
    }

    public final QuestionStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = (this.status.hashCode() + (this.name.hashCode() * 31)) * 31;
        String str = this.id;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.response;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        QuestionStatus questionStatus = this.declarationStatus;
        return iHashCode3 + (questionStatus != null ? questionStatus.hashCode() : 0);
    }

    public String toString() {
        String str = this.name;
        QuestionStatus questionStatus = this.status;
        String str2 = this.id;
        String str3 = this.response;
        QuestionStatus questionStatus2 = this.declarationStatus;
        StringBuilder sb = new StringBuilder("Assessment(name=");
        sb.append(str);
        sb.append(", status=");
        sb.append(questionStatus);
        sb.append(", id=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", response=", str3, ", declarationStatus=");
        sb.append(questionStatus2);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
