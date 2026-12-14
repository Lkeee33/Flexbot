package com.withpersona.sdk2.inquiry.tracking.network;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/network/EncryptedTrackingEventsRequest;", "", "", "keyVersion", "encryptedKey", "event", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/tracking/network/EncryptedTrackingEventsRequest;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EncryptedTrackingEventsRequest {
    public final String encryptedKey;
    public final String event;
    public final String keyVersion;

    public EncryptedTrackingEventsRequest(@Json(name = "key_version") String str, @Json(name = "encrypted_key") String str2, @Json(name = "event") String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.keyVersion = str;
        this.encryptedKey = str2;
        this.event = str3;
    }

    public static /* synthetic */ EncryptedTrackingEventsRequest copy$default(EncryptedTrackingEventsRequest encryptedTrackingEventsRequest, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = encryptedTrackingEventsRequest.keyVersion;
        }
        if ((i2 & 2) != 0) {
            str2 = encryptedTrackingEventsRequest.encryptedKey;
        }
        if ((i2 & 4) != 0) {
            str3 = encryptedTrackingEventsRequest.event;
        }
        return encryptedTrackingEventsRequest.copy(str, str2, str3);
    }

    public final EncryptedTrackingEventsRequest copy(@Json(name = "key_version") String keyVersion, @Json(name = "encrypted_key") String encryptedKey, @Json(name = "event") String event) {
        keyVersion.getClass();
        encryptedKey.getClass();
        event.getClass();
        return new EncryptedTrackingEventsRequest(keyVersion, encryptedKey, event);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EncryptedTrackingEventsRequest)) {
            return false;
        }
        EncryptedTrackingEventsRequest encryptedTrackingEventsRequest = (EncryptedTrackingEventsRequest) obj;
        return Intrinsics.areEqual(this.keyVersion, encryptedTrackingEventsRequest.keyVersion) && Intrinsics.areEqual(this.encryptedKey, encryptedTrackingEventsRequest.encryptedKey) && Intrinsics.areEqual(this.event, encryptedTrackingEventsRequest.event);
    }

    public final int hashCode() {
        return this.event.hashCode() + c$$ExternalSyntheticOutline0.m(this.keyVersion.hashCode() * 31, 31, this.encryptedKey);
    }

    public final String toString() {
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("EncryptedTrackingEventsRequest(keyVersion=", this.keyVersion, ", encryptedKey=", this.encryptedKey, ", event="), this.event, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
