package com.iloq.lock.communication.sdk.a.e.b.b;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.ArrayList;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes15.dex */
public final class e1 {
    public final SecretKeySpec IloqLockCommunicationSdkApi;
    public final byte[] e1;
    public final byte[] getKeyId;
    public final byte[] getNfcDeviceType;
    public final ArrayList openLock;
    public final String readNfcDeviceInfo;

    public e1(byte[] bArr, ArrayList arrayList, String str, byte[] bArr2, SecretKeySpec secretKeySpec, byte[] bArr3) {
        Intrinsics.checkNotNullParameter(bArr, "");
        Intrinsics.checkNotNullParameter(arrayList, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bArr2, "");
        Intrinsics.checkNotNullParameter(secretKeySpec, "");
        Intrinsics.checkNotNullParameter(bArr3, "");
        this.e1 = bArr;
        this.openLock = arrayList;
        this.readNfcDeviceInfo = str;
        this.getNfcDeviceType = bArr2;
        this.IloqLockCommunicationSdkApi = secretKeySpec;
        this.getKeyId = bArr3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(e1.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "");
        e1 e1Var = (e1) obj;
        return Arrays.equals(this.e1, e1Var.e1) && Intrinsics.areEqual(this.openLock, e1Var.openLock);
    }

    public final int hashCode() {
        return this.openLock.hashCode() + (Arrays.hashCode(this.e1) * 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.e1);
        String string2 = Arrays.toString(this.getNfcDeviceType);
        String string3 = Arrays.toString(this.getKeyId);
        StringBuilder sb = new StringBuilder("MutualDataRequest(mutualData=");
        sb.append(string);
        sb.append(", lockingSystemBytesList=");
        sb.append(this.openLock);
        sb.append(", iLoqTimeHex=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, this.readNfcDeviceInfo, ", authIv=", string2, ", authKey=");
        sb.append(this.IloqLockCommunicationSdkApi);
        sb.append(", authKeyBytes=");
        sb.append(string3);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
