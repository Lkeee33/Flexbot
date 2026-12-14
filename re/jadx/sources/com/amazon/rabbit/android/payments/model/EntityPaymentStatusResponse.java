package com.amazon.rabbit.android.payments.model;

import a.D$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EntityPaymentStatusResponse.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J7\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/payments/model/EntityPaymentStatusResponse;", "Ljava/io/Serializable;", "errorCode", "", "successfulScannableIds", "", "failedScannableIds", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getErrorCode", "()Ljava/lang/String;", "getSuccessfulScannableIds", "()Ljava/util/List;", "getFailedScannableIds", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "PaymentSDKModule_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EntityPaymentStatusResponse implements Serializable {
    private final String errorCode;
    private final List<String> failedScannableIds;
    private final List<String> successfulScannableIds;
    public static final String NO_ERROR = "NO_ERROR";
    public static final String NETWORK_FAILURE = "NETWORK_FAILURE";

    public EntityPaymentStatusResponse(String errorCode, List<String> list, List<String> list2) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        this.errorCode = errorCode;
        this.successfulScannableIds = list;
        this.failedScannableIds = list2;
    }

    public /* synthetic */ EntityPaymentStatusResponse(String str, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? NO_ERROR : str, list, list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EntityPaymentStatusResponse copy$default(EntityPaymentStatusResponse entityPaymentStatusResponse, String str, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = entityPaymentStatusResponse.errorCode;
        }
        if ((i2 & 2) != 0) {
            list = entityPaymentStatusResponse.successfulScannableIds;
        }
        if ((i2 & 4) != 0) {
            list2 = entityPaymentStatusResponse.failedScannableIds;
        }
        return entityPaymentStatusResponse.copy(str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    public final List<String> component2() {
        return this.successfulScannableIds;
    }

    public final List<String> component3() {
        return this.failedScannableIds;
    }

    public final EntityPaymentStatusResponse copy(String errorCode, List<String> successfulScannableIds, List<String> failedScannableIds) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        return new EntityPaymentStatusResponse(errorCode, successfulScannableIds, failedScannableIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntityPaymentStatusResponse)) {
            return false;
        }
        EntityPaymentStatusResponse entityPaymentStatusResponse = (EntityPaymentStatusResponse) other;
        return Intrinsics.areEqual(this.errorCode, entityPaymentStatusResponse.errorCode) && Intrinsics.areEqual(this.successfulScannableIds, entityPaymentStatusResponse.successfulScannableIds) && Intrinsics.areEqual(this.failedScannableIds, entityPaymentStatusResponse.failedScannableIds);
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final List<String> getFailedScannableIds() {
        return this.failedScannableIds;
    }

    public final List<String> getSuccessfulScannableIds() {
        return this.successfulScannableIds;
    }

    public int hashCode() {
        int iHashCode = this.errorCode.hashCode() * 31;
        List<String> list = this.successfulScannableIds;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.failedScannableIds;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        String str = this.errorCode;
        List<String> list = this.successfulScannableIds;
        return D$$ExternalSyntheticOutline0.m(V$$ExternalSyntheticOutline0.m("EntityPaymentStatusResponse(errorCode=", str, ", successfulScannableIds=", ", failedScannableIds=", list), this.failedScannableIds, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
