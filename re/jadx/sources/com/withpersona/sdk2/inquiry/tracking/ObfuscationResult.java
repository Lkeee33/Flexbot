package com.withpersona.sdk2.inquiry.tracking;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
public final class ObfuscationResult {
    public final String encryptedKey;
    public final String encryptedPayload;

    public ObfuscationResult(String str, String str2) {
        this.encryptedPayload = str;
        this.encryptedKey = str2;
    }

    public static ObfuscationResult copy$default(ObfuscationResult obfuscationResult, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = obfuscationResult.encryptedPayload;
        }
        if ((i2 & 2) != 0) {
            str2 = obfuscationResult.encryptedKey;
        }
        obfuscationResult.getClass();
        str.getClass();
        str2.getClass();
        return new ObfuscationResult(str, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ObfuscationResult)) {
            return false;
        }
        ObfuscationResult obfuscationResult = (ObfuscationResult) obj;
        return Intrinsics.areEqual(this.encryptedPayload, obfuscationResult.encryptedPayload) && Intrinsics.areEqual(this.encryptedKey, obfuscationResult.encryptedKey);
    }

    public final int hashCode() {
        return this.encryptedKey.hashCode() + (this.encryptedPayload.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("ObfuscationResult(encryptedPayload=", this.encryptedPayload, ", encryptedKey=", this.encryptedKey, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
