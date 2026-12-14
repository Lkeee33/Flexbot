package com.amazon.lmmaps.poisearch;

import a.Q$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CdaService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/lmmaps/poisearch/CdaUnlockFuelCardResponse;", "", "responseCode", "", "responseMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getResponseCode", "()Ljava/lang/String;", "getResponseMessage", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CdaUnlockFuelCardResponse {
    private final String responseCode;
    private final String responseMessage;

    /* JADX WARN: Multi-variable type inference failed */
    public CdaUnlockFuelCardResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public CdaUnlockFuelCardResponse(String responseCode, String responseMessage) {
        Intrinsics.checkNotNullParameter(responseCode, "responseCode");
        Intrinsics.checkNotNullParameter(responseMessage, "responseMessage");
        this.responseCode = responseCode;
        this.responseMessage = responseMessage;
    }

    public /* synthetic */ CdaUnlockFuelCardResponse(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2);
    }

    public static /* synthetic */ CdaUnlockFuelCardResponse copy$default(CdaUnlockFuelCardResponse cdaUnlockFuelCardResponse, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cdaUnlockFuelCardResponse.responseCode;
        }
        if ((i2 & 2) != 0) {
            str2 = cdaUnlockFuelCardResponse.responseMessage;
        }
        return cdaUnlockFuelCardResponse.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getResponseCode() {
        return this.responseCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResponseMessage() {
        return this.responseMessage;
    }

    public final CdaUnlockFuelCardResponse copy(String responseCode, String responseMessage) {
        Intrinsics.checkNotNullParameter(responseCode, "responseCode");
        Intrinsics.checkNotNullParameter(responseMessage, "responseMessage");
        return new CdaUnlockFuelCardResponse(responseCode, responseMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CdaUnlockFuelCardResponse)) {
            return false;
        }
        CdaUnlockFuelCardResponse cdaUnlockFuelCardResponse = (CdaUnlockFuelCardResponse) other;
        return Intrinsics.areEqual(this.responseCode, cdaUnlockFuelCardResponse.responseCode) && Intrinsics.areEqual(this.responseMessage, cdaUnlockFuelCardResponse.responseMessage);
    }

    public final String getResponseCode() {
        return this.responseCode;
    }

    public final String getResponseMessage() {
        return this.responseMessage;
    }

    public int hashCode() {
        return this.responseMessage.hashCode() + (this.responseCode.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("CdaUnlockFuelCardResponse(responseCode=", this.responseCode, ", responseMessage=", this.responseMessage, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
