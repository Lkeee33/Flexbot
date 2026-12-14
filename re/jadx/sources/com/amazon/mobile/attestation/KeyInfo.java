package com.amazon.mobile.attestation;

import a.F$$ExternalSyntheticOutline1;
import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyInfo.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/amazon/mobile/attestation/KeyInfo;", "", "keyId", "", "expiration", "", "region", "<init>", "(Ljava/lang/String;JLjava/lang/String;)V", "getKeyId", "()Ljava/lang/String;", "getExpiration", "()J", "getRegion", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class KeyInfo {
    private final long expiration;
    private final String keyId;
    private final String region;

    public KeyInfo(String keyId, long j2, String region) {
        Intrinsics.checkNotNullParameter(keyId, "keyId");
        Intrinsics.checkNotNullParameter(region, "region");
        this.keyId = keyId;
        this.expiration = j2;
        this.region = region;
    }

    public static /* synthetic */ KeyInfo copy$default(KeyInfo keyInfo, String str, long j2, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = keyInfo.keyId;
        }
        if ((i2 & 2) != 0) {
            j2 = keyInfo.expiration;
        }
        if ((i2 & 4) != 0) {
            str2 = keyInfo.region;
        }
        return keyInfo.copy(str, j2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKeyId() {
        return this.keyId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getExpiration() {
        return this.expiration;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    public final KeyInfo copy(String keyId, long expiration, String region) {
        Intrinsics.checkNotNullParameter(keyId, "keyId");
        Intrinsics.checkNotNullParameter(region, "region");
        return new KeyInfo(keyId, expiration, region);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeyInfo)) {
            return false;
        }
        KeyInfo keyInfo = (KeyInfo) other;
        return Intrinsics.areEqual(this.keyId, keyInfo.keyId) && this.expiration == keyInfo.expiration && Intrinsics.areEqual(this.region, keyInfo.region);
    }

    public final long getExpiration() {
        return this.expiration;
    }

    public final String getKeyId() {
        return this.keyId;
    }

    public final String getRegion() {
        return this.region;
    }

    public int hashCode() {
        return this.region.hashCode() + F$$ExternalSyntheticOutline1.m(this.keyId.hashCode() * 31, 31, this.expiration);
    }

    public String toString() {
        String str = this.keyId;
        long j2 = this.expiration;
        return MetricSchema$$ExternalSyntheticOutline1.m(DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(j2, "KeyInfo(keyId=", str, ", expiration="), ", region=", this.region, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
