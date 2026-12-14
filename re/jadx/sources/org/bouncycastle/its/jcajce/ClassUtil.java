package org.bouncycastle.its.jcajce;

import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: loaded from: classes12.dex */
class ClassUtil {
    public static AlgorithmParameterSpec getGCMSpec(byte[] bArr, int i2) {
        return new GCMParameterSpec(i2, bArr);
    }
}
