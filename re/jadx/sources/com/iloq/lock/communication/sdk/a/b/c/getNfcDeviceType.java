package com.iloq.lock.communication.sdk.a.b.c;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes15.dex */
public final class getNfcDeviceType {
    public final String IloqLockCommunicationSdkApi;
    public final String e1;

    public getNfcDeviceType(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.IloqLockCommunicationSdkApi = str;
        this.e1 = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof getNfcDeviceType)) {
            return false;
        }
        getNfcDeviceType getnfcdevicetype = (getNfcDeviceType) obj;
        return Intrinsics.areEqual(this.IloqLockCommunicationSdkApi, getnfcdevicetype.IloqLockCommunicationSdkApi) && Intrinsics.areEqual(this.e1, getnfcdevicetype.e1);
    }

    public final int hashCode() {
        return this.e1.hashCode() + (this.IloqLockCommunicationSdkApi.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("SessionSecret(sessionCmacSecret=", this.IloqLockCommunicationSdkApi, ", sessionAesSecret=", this.e1, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
