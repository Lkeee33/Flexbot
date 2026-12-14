package aws.smithy.kotlin.runtime.hashing;

import kotlin.Metadata;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Crc32c.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/hashing/Crc32c;", "Laws/smithy/kotlin/runtime/hashing/Crc32Base;", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Crc32c extends Crc32Base {
    public final CRC32CImpl md = new CRC32CImpl();

    @Override // aws.smithy.kotlin.runtime.hashing.Crc32Base
    /* JADX INFO: renamed from: digestValue-pVg5ArA */
    public final int mo10463digestValuepVg5ArA() {
        return UInt.m21624constructorimpl(~this.md.crc);
    }

    @Override // aws.smithy.kotlin.runtime.hashing.HashFunction
    public final void reset() {
        this.md.crc = -1;
    }

    @Override // aws.smithy.kotlin.runtime.hashing.HashFunction
    public final void update(byte[] input, int i2, int i3) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.md.update(input, i2, i3);
    }
}
