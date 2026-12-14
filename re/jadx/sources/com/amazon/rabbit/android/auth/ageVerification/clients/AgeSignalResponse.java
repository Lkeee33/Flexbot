package com.amazon.rabbit.android.auth.ageVerification.clients;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.play.agesignals.AgeSignalsResult;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GooglePlayAgeSignalsClient.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000 *2\u00020\u0001:\u0001*B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003JJ\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010%J\u0014\u0010&\u001a\u00020\u001e2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0005HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000fR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006+"}, d2 = {"Lcom/amazon/rabbit/android/auth/ageVerification/clients/AgeSignalResponse;", "", "userStatus", "", "installId", "", "ageLowerBound", "ageUpperBound", "mostRecentApprovalDate", "Ljava/util/Date;", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Date;)V", "getUserStatus", "()Ljava/lang/Integer;", "setUserStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getInstallId", "()Ljava/lang/String;", "setInstallId", "(Ljava/lang/String;)V", "getAgeLowerBound", "setAgeLowerBound", "getAgeUpperBound", "setAgeUpperBound", "getMostRecentApprovalDate", "()Ljava/util/Date;", "setMostRecentApprovalDate", "(Ljava/util/Date;)V", "isValid", "", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Date;)Lcom/amazon/rabbit/android/auth/ageVerification/clients/AgeSignalResponse;", "equals", "other", "hashCode", "toString", "Companion", "RabbitAndroidAuth_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AgeSignalResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Integer ageLowerBound;
    private Integer ageUpperBound;
    private String installId;
    private Date mostRecentApprovalDate;
    private Integer userStatus;

    /* JADX INFO: compiled from: GooglePlayAgeSignalsClient.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/auth/ageVerification/clients/AgeSignalResponse$Companion;", "", "<init>", "()V", "from", "Lcom/amazon/rabbit/android/auth/ageVerification/clients/AgeSignalResponse;", "result", "Lcom/google/android/play/agesignals/AgeSignalsResult;", "RabbitAndroidAuth_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AgeSignalResponse from(AgeSignalsResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new AgeSignalResponse(result.userStatus(), result.installId(), result.ageLower(), result.ageUpper(), result.mostRecentApprovalDate());
        }
    }

    public AgeSignalResponse(Integer num, String str, Integer num2, Integer num3, Date date) {
        this.userStatus = num;
        this.installId = str;
        this.ageLowerBound = num2;
        this.ageUpperBound = num3;
        this.mostRecentApprovalDate = date;
    }

    public static /* synthetic */ AgeSignalResponse copy$default(AgeSignalResponse ageSignalResponse, Integer num, String str, Integer num2, Integer num3, Date date, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = ageSignalResponse.userStatus;
        }
        if ((i2 & 2) != 0) {
            str = ageSignalResponse.installId;
        }
        if ((i2 & 4) != 0) {
            num2 = ageSignalResponse.ageLowerBound;
        }
        if ((i2 & 8) != 0) {
            num3 = ageSignalResponse.ageUpperBound;
        }
        if ((i2 & 16) != 0) {
            date = ageSignalResponse.mostRecentApprovalDate;
        }
        Date date2 = date;
        Integer num4 = num2;
        return ageSignalResponse.copy(num, str, num4, num3, date2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getUserStatus() {
        return this.userStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInstallId() {
        return this.installId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getAgeLowerBound() {
        return this.ageLowerBound;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getAgeUpperBound() {
        return this.ageUpperBound;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Date getMostRecentApprovalDate() {
        return this.mostRecentApprovalDate;
    }

    public final AgeSignalResponse copy(Integer userStatus, String installId, Integer ageLowerBound, Integer ageUpperBound, Date mostRecentApprovalDate) {
        return new AgeSignalResponse(userStatus, installId, ageLowerBound, ageUpperBound, mostRecentApprovalDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AgeSignalResponse)) {
            return false;
        }
        AgeSignalResponse ageSignalResponse = (AgeSignalResponse) other;
        return Intrinsics.areEqual(this.userStatus, ageSignalResponse.userStatus) && Intrinsics.areEqual(this.installId, ageSignalResponse.installId) && Intrinsics.areEqual(this.ageLowerBound, ageSignalResponse.ageLowerBound) && Intrinsics.areEqual(this.ageUpperBound, ageSignalResponse.ageUpperBound) && Intrinsics.areEqual(this.mostRecentApprovalDate, ageSignalResponse.mostRecentApprovalDate);
    }

    public final Integer getAgeLowerBound() {
        return this.ageLowerBound;
    }

    public final Integer getAgeUpperBound() {
        return this.ageUpperBound;
    }

    public final String getInstallId() {
        return this.installId;
    }

    public final Date getMostRecentApprovalDate() {
        return this.mostRecentApprovalDate;
    }

    public final Integer getUserStatus() {
        return this.userStatus;
    }

    public int hashCode() {
        Integer num = this.userStatus;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.installId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.ageLowerBound;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.ageUpperBound;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Date date = this.mostRecentApprovalDate;
        return iHashCode4 + (date != null ? date.hashCode() : 0);
    }

    public final boolean isValid() {
        Integer num = this.userStatus;
        if (num != null) {
            return num == null || num.intValue() != 4;
        }
        return false;
    }

    public final void setAgeLowerBound(Integer num) {
        this.ageLowerBound = num;
    }

    public final void setAgeUpperBound(Integer num) {
        this.ageUpperBound = num;
    }

    public final void setInstallId(String str) {
        this.installId = str;
    }

    public final void setMostRecentApprovalDate(Date date) {
        this.mostRecentApprovalDate = date;
    }

    public final void setUserStatus(Integer num) {
        this.userStatus = num;
    }

    public String toString() {
        Integer num = this.userStatus;
        String str = this.installId;
        Integer num2 = this.ageLowerBound;
        Integer num3 = this.ageUpperBound;
        Date date = this.mostRecentApprovalDate;
        StringBuilder sb = new StringBuilder("AgeSignalResponse(userStatus=");
        sb.append(num);
        sb.append(", installId=");
        sb.append(str);
        sb.append(", ageLowerBound=");
        Util$$ExternalSyntheticOutline0.m(sb, num2, ", ageUpperBound=", num3, ", mostRecentApprovalDate=");
        sb.append(date);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
