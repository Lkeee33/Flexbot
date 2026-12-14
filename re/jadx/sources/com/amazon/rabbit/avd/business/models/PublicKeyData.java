package com.amazon.rabbit.avd.business.models;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.texmexconfig.models.Constants;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PublicKeyData.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/avd/business/models/PublicKeyData;", "", "keyId", "", "publicKey", Constants.TEXMEX_TTL, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;D)V", "getKeyId", "()Ljava/lang/String;", "getPublicKey", "getTtl", "()D", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PublicKeyData {
    private final String keyId;
    private final String publicKey;
    private final double ttl;

    public PublicKeyData(String keyId, String publicKey, double d2) {
        Intrinsics.checkNotNullParameter(keyId, "keyId");
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        this.keyId = keyId;
        this.publicKey = publicKey;
        this.ttl = d2;
    }

    public static /* synthetic */ PublicKeyData copy$default(PublicKeyData publicKeyData, String str, String str2, double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = publicKeyData.keyId;
        }
        if ((i2 & 2) != 0) {
            str2 = publicKeyData.publicKey;
        }
        if ((i2 & 4) != 0) {
            d2 = publicKeyData.ttl;
        }
        return publicKeyData.copy(str, str2, d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKeyId() {
        return this.keyId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPublicKey() {
        return this.publicKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getTtl() {
        return this.ttl;
    }

    public final PublicKeyData copy(String keyId, String publicKey, double ttl) {
        Intrinsics.checkNotNullParameter(keyId, "keyId");
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        return new PublicKeyData(keyId, publicKey, ttl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PublicKeyData)) {
            return false;
        }
        PublicKeyData publicKeyData = (PublicKeyData) other;
        return Intrinsics.areEqual(this.keyId, publicKeyData.keyId) && Intrinsics.areEqual(this.publicKey, publicKeyData.publicKey) && Double.compare(this.ttl, publicKeyData.ttl) == 0;
    }

    public final String getKeyId() {
        return this.keyId;
    }

    public final String getPublicKey() {
        return this.publicKey;
    }

    public final double getTtl() {
        return this.ttl;
    }

    public int hashCode() {
        return Double.hashCode(this.ttl) + c$$ExternalSyntheticOutline0.m(this.keyId.hashCode() * 31, 31, this.publicKey);
    }

    public String toString() {
        String str = this.keyId;
        String str2 = this.publicKey;
        return zzbe$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("PublicKeyData(keyId=", str, ", publicKey=", str2, ", ttl="), this.ttl, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
