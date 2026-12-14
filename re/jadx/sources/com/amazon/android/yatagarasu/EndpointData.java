package com.amazon.android.yatagarasu;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Endpoint.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/android/yatagarasu/EndpointData;", "", "name", "", "baseUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getBaseUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidYatagarasu_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class EndpointData {
    private final String baseUrl;
    private final String name;

    public EndpointData(String name, String baseUrl) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        this.name = name;
        this.baseUrl = baseUrl;
    }

    public static /* synthetic */ EndpointData copy$default(EndpointData endpointData, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = endpointData.name;
        }
        if ((i2 & 2) != 0) {
            str2 = endpointData.baseUrl;
        }
        return endpointData.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final EndpointData copy(String name, String baseUrl) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        return new EndpointData(name, baseUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EndpointData)) {
            return false;
        }
        EndpointData endpointData = (EndpointData) other;
        return Intrinsics.areEqual(this.name, endpointData.name) && Intrinsics.areEqual(this.baseUrl, endpointData.baseUrl);
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.baseUrl.hashCode() + (this.name.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("EndpointData(name=", this.name, ", baseUrl=", this.baseUrl, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
