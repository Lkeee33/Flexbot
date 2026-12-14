package com.amazon.helperdomainservice.messagebus;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnPairWithHelperRequest.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/UnPairWithHelperRequest;", "", "driverShortSessionId", "", "(Ljava/lang/String;)V", "getDriverShortSessionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class UnPairWithHelperRequest {
    private final String driverShortSessionId;

    /* JADX WARN: Multi-variable type inference failed */
    public UnPairWithHelperRequest() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public UnPairWithHelperRequest(String str) {
        this.driverShortSessionId = str;
    }

    public /* synthetic */ UnPairWithHelperRequest(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str);
    }

    public static /* synthetic */ UnPairWithHelperRequest copy$default(UnPairWithHelperRequest unPairWithHelperRequest, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = unPairWithHelperRequest.driverShortSessionId;
        }
        return unPairWithHelperRequest.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDriverShortSessionId() {
        return this.driverShortSessionId;
    }

    public final UnPairWithHelperRequest copy(String driverShortSessionId) {
        return new UnPairWithHelperRequest(driverShortSessionId);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof UnPairWithHelperRequest) && Intrinsics.areEqual(this.driverShortSessionId, ((UnPairWithHelperRequest) other).driverShortSessionId);
        }
        return true;
    }

    public final String getDriverShortSessionId() {
        return this.driverShortSessionId;
    }

    public int hashCode() {
        String str = this.driverShortSessionId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return G$$ExternalSyntheticOutline0.m(new StringBuilder("UnPairWithHelperRequest(driverShortSessionId="), this.driverShortSessionId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
