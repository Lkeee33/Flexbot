package com.amazon.rabbit.android.dvic.business.servicerequesttaskhandler;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DVICServiceRequestModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/servicerequesttaskhandler/DVICServiceRequestOutput;", "", "status", "", "response", "Lcom/google/gson/JsonObject;", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "getStatus", "()Ljava/lang/String;", "getResponse", "()Lcom/google/gson/JsonObject;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DVICServiceRequestOutput {
    public static final int $stable = 8;
    private final JsonObject response;
    private final String status;

    public DVICServiceRequestOutput(String status, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.response = jsonObject;
    }

    public static /* synthetic */ DVICServiceRequestOutput copy$default(DVICServiceRequestOutput dVICServiceRequestOutput, String str, JsonObject jsonObject, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dVICServiceRequestOutput.status;
        }
        if ((i2 & 2) != 0) {
            jsonObject = dVICServiceRequestOutput.response;
        }
        return dVICServiceRequestOutput.copy(str, jsonObject);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonObject getResponse() {
        return this.response;
    }

    public final DVICServiceRequestOutput copy(String status, JsonObject response) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new DVICServiceRequestOutput(status, response);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DVICServiceRequestOutput)) {
            return false;
        }
        DVICServiceRequestOutput dVICServiceRequestOutput = (DVICServiceRequestOutput) other;
        return Intrinsics.areEqual(this.status, dVICServiceRequestOutput.status) && Intrinsics.areEqual(this.response, dVICServiceRequestOutput.response);
    }

    public final JsonObject getResponse() {
        return this.response;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        JsonObject jsonObject = this.response;
        return iHashCode + (jsonObject == null ? 0 : jsonObject.hashCode());
    }

    public String toString() {
        return "DVICServiceRequestOutput(status=" + this.status + ", response=" + this.response + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
