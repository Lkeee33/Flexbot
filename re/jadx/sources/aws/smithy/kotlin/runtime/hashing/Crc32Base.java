package aws.smithy.kotlin.runtime.hashing;

import kotlin.Metadata;
import kotlin.UInt;

/* JADX INFO: compiled from: Crc32.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/hashing/Crc32Base;", "Laws/smithy/kotlin/runtime/hashing/HashFunction;", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class Crc32Base implements HashFunction {
    @Override // aws.smithy.kotlin.runtime.hashing.HashFunction
    public final byte[] digest() {
        int iMo10463digestValuepVg5ArA = mo10463digestValuepVg5ArA();
        reset();
        return new byte[]{(byte) UInt.m21624constructorimpl(UInt.m21624constructorimpl(iMo10463digestValuepVg5ArA >>> 24) & 255), (byte) UInt.m21624constructorimpl(UInt.m21624constructorimpl(iMo10463digestValuepVg5ArA >>> 16) & 255), (byte) UInt.m21624constructorimpl(UInt.m21624constructorimpl(iMo10463digestValuepVg5ArA >>> 8) & 255), (byte) UInt.m21624constructorimpl(iMo10463digestValuepVg5ArA & 255)};
    }

    /* JADX INFO: renamed from: digestValue-pVg5ArA */
    public abstract int mo10463digestValuepVg5ArA();

    @Override // aws.smithy.kotlin.runtime.hashing.HashFunction
    public final int getBlockSizeBytes() {
        return 4;
    }
}
