package com.withpersona.sdk2.inquiry.tracking.network;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\u0007\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/network/PublicKeyResponse;", "", "", "version", "publicKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/network/PublicKeyResponse;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PublicKeyResponse {
    public final String publicKey;
    public final String version;

    public PublicKeyResponse(@Json(name = "version") String str, @Json(name = "publicKey") String str2) {
        str.getClass();
        str2.getClass();
        this.version = str;
        this.publicKey = str2;
    }

    public static /* synthetic */ PublicKeyResponse copy$default(PublicKeyResponse publicKeyResponse, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = publicKeyResponse.version;
        }
        if ((i2 & 2) != 0) {
            str2 = publicKeyResponse.publicKey;
        }
        return publicKeyResponse.copy(str, str2);
    }

    public final PublicKeyResponse copy(@Json(name = "version") String version, @Json(name = "publicKey") String publicKey) {
        version.getClass();
        publicKey.getClass();
        return new PublicKeyResponse(version, publicKey);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PublicKeyResponse)) {
            return false;
        }
        PublicKeyResponse publicKeyResponse = (PublicKeyResponse) obj;
        return Intrinsics.areEqual(this.version, publicKeyResponse.version) && Intrinsics.areEqual(this.publicKey, publicKeyResponse.publicKey);
    }

    public final int hashCode() {
        return this.publicKey.hashCode() + (this.version.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("PublicKeyResponse(version=", this.version, ", publicKey=", this.publicKey, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
