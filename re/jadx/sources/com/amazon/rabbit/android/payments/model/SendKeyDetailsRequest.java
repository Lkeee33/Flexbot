package com.amazon.rabbit.android.payments.model;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SendKeyDetailsRequest.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/payments/model/SendKeyDetailsRequest;", "Ljava/io/Serializable;", "public_key", "", "agent_id", "device_id", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPublic_key", "()Ljava/lang/String;", "getAgent_id", "getDevice_id", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "PaymentSDKModule_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SendKeyDetailsRequest implements Serializable {
    private final String agent_id;
    private final String device_id;
    private final String public_key;

    public SendKeyDetailsRequest(String public_key, String agent_id, String device_id) {
        Intrinsics.checkNotNullParameter(public_key, "public_key");
        Intrinsics.checkNotNullParameter(agent_id, "agent_id");
        Intrinsics.checkNotNullParameter(device_id, "device_id");
        this.public_key = public_key;
        this.agent_id = agent_id;
        this.device_id = device_id;
    }

    public static /* synthetic */ SendKeyDetailsRequest copy$default(SendKeyDetailsRequest sendKeyDetailsRequest, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sendKeyDetailsRequest.public_key;
        }
        if ((i2 & 2) != 0) {
            str2 = sendKeyDetailsRequest.agent_id;
        }
        if ((i2 & 4) != 0) {
            str3 = sendKeyDetailsRequest.device_id;
        }
        return sendKeyDetailsRequest.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPublic_key() {
        return this.public_key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAgent_id() {
        return this.agent_id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDevice_id() {
        return this.device_id;
    }

    public final SendKeyDetailsRequest copy(String public_key, String agent_id, String device_id) {
        Intrinsics.checkNotNullParameter(public_key, "public_key");
        Intrinsics.checkNotNullParameter(agent_id, "agent_id");
        Intrinsics.checkNotNullParameter(device_id, "device_id");
        return new SendKeyDetailsRequest(public_key, agent_id, device_id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SendKeyDetailsRequest)) {
            return false;
        }
        SendKeyDetailsRequest sendKeyDetailsRequest = (SendKeyDetailsRequest) other;
        return Intrinsics.areEqual(this.public_key, sendKeyDetailsRequest.public_key) && Intrinsics.areEqual(this.agent_id, sendKeyDetailsRequest.agent_id) && Intrinsics.areEqual(this.device_id, sendKeyDetailsRequest.device_id);
    }

    public final String getAgent_id() {
        return this.agent_id;
    }

    public final String getDevice_id() {
        return this.device_id;
    }

    public final String getPublic_key() {
        return this.public_key;
    }

    public int hashCode() {
        return this.device_id.hashCode() + c$$ExternalSyntheticOutline0.m(this.public_key.hashCode() * 31, 31, this.agent_id);
    }

    public String toString() {
        String str = this.public_key;
        String str2 = this.agent_id;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("SendKeyDetailsRequest(public_key=", str, ", agent_id=", str2, ", device_id="), this.device_id, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
