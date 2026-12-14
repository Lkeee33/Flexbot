package com.amazon.mobile.attestation;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyStore.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/mobile/attestation/KeyCreation;", "", "type", "", "retryCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getType", "()Ljava/lang/String;", "getRetryCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/amazon/mobile/attestation/KeyCreation;", "equals", "", "other", "hashCode", "toString", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class KeyCreation {
    private final Integer retryCount;
    private final String type;

    public KeyCreation(String type, Integer num) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.retryCount = num;
    }

    public static /* synthetic */ KeyCreation copy$default(KeyCreation keyCreation, String str, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = keyCreation.type;
        }
        if ((i2 & 2) != 0) {
            num = keyCreation.retryCount;
        }
        return keyCreation.copy(str, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getRetryCount() {
        return this.retryCount;
    }

    public final KeyCreation copy(String type, Integer retryCount) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new KeyCreation(type, retryCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeyCreation)) {
            return false;
        }
        KeyCreation keyCreation = (KeyCreation) other;
        return Intrinsics.areEqual(this.type, keyCreation.type) && Intrinsics.areEqual(this.retryCount, keyCreation.retryCount);
    }

    public final Integer getRetryCount() {
        return this.retryCount;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        Integer num = this.retryCount;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "KeyCreation(type=" + this.type + ", retryCount=" + this.retryCount + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
