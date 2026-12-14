package aws.smithy.kotlin.runtime.hashing;

import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;

/* JADX INFO: compiled from: Sha1JVM.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/hashing/Sha1;", "Laws/smithy/kotlin/runtime/hashing/Sha1Base;", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Sha1 extends Sha1Base {
    public final MessageDigest md = MessageDigest.getInstance(McElieceCCA2KeyGenParameterSpec.SHA1);

    @Override // aws.smithy.kotlin.runtime.hashing.HashFunction
    public final byte[] digest() {
        byte[] bArrDigest = this.md.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return bArrDigest;
    }

    @Override // aws.smithy.kotlin.runtime.hashing.HashFunction
    public final void update(byte[] input, int i2, int i3) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.md.update(input, i2, i3);
    }
}
