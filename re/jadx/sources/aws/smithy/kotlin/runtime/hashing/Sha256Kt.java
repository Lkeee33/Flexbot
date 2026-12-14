package aws.smithy.kotlin.runtime.hashing;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Sha256.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Sha256Kt {
    public static final byte[] sha256(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return HashFunctionKt.hash(new Sha256(), bArr);
    }
}
