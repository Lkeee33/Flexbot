package com.amazon.rabbit.android.dvic.models;

import a.C0742g$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DVICStateMachineDataModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/dvic/models/WrappedResponse;", "", "response", "Lcom/amazon/rabbit/android/dvic/models/ResponseMessage;", "status", "", "Error", "Cause", "<init>", "(Lcom/amazon/rabbit/android/dvic/models/ResponseMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getResponse", "()Lcom/amazon/rabbit/android/dvic/models/ResponseMessage;", "getStatus", "()Ljava/lang/String;", "getError", "getCause", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WrappedResponse {
    public static final int $stable = 8;
    private final String Cause;
    private final String Error;
    private final ResponseMessage response;
    private final String status;

    public WrappedResponse() {
        this(null, null, null, null, 15, null);
    }

    public WrappedResponse(ResponseMessage responseMessage, String str, String str2, String str3) {
        this.response = responseMessage;
        this.status = str;
        this.Error = str2;
        this.Cause = str3;
    }

    public /* synthetic */ WrappedResponse(ResponseMessage responseMessage, String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : responseMessage, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3);
    }

    public static /* synthetic */ WrappedResponse copy$default(WrappedResponse wrappedResponse, ResponseMessage responseMessage, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            responseMessage = wrappedResponse.response;
        }
        if ((i2 & 2) != 0) {
            str = wrappedResponse.status;
        }
        if ((i2 & 4) != 0) {
            str2 = wrappedResponse.Error;
        }
        if ((i2 & 8) != 0) {
            str3 = wrappedResponse.Cause;
        }
        return wrappedResponse.copy(responseMessage, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResponseMessage getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getError() {
        return this.Error;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCause() {
        return this.Cause;
    }

    public final WrappedResponse copy(ResponseMessage response, String status, String Error, String Cause) {
        return new WrappedResponse(response, status, Error, Cause);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WrappedResponse)) {
            return false;
        }
        WrappedResponse wrappedResponse = (WrappedResponse) other;
        return Intrinsics.areEqual(this.response, wrappedResponse.response) && Intrinsics.areEqual(this.status, wrappedResponse.status) && Intrinsics.areEqual(this.Error, wrappedResponse.Error) && Intrinsics.areEqual(this.Cause, wrappedResponse.Cause);
    }

    public final String getCause() {
        return this.Cause;
    }

    public final String getError() {
        return this.Error;
    }

    public final ResponseMessage getResponse() {
        return this.response;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        ResponseMessage responseMessage = this.response;
        int iHashCode = (responseMessage == null ? 0 : responseMessage.hashCode()) * 31;
        String str = this.status;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.Error;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.Cause;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        ResponseMessage responseMessage = this.response;
        String str = this.status;
        String str2 = this.Error;
        String str3 = this.Cause;
        StringBuilder sb = new StringBuilder("WrappedResponse(response=");
        sb.append(responseMessage);
        sb.append(", status=");
        sb.append(str);
        sb.append(", Error=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str2, ", Cause=", str3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
