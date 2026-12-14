package aws.smithy.kotlin.runtime.hashing;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Sha1.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Sha1Kt {
    public static final byte[] sha1(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return HashFunctionKt.hash(new Sha1(), bArr);
    }
}
