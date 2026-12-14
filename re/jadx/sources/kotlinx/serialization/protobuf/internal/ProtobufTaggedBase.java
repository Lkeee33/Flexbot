package kotlinx.serialization.protobuf.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: ProtobufTaggedBase.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/serialization/protobuf/internal/ProtobufTaggedBase;", "", "<init>", "()V", "kotlinx-serialization-protobuf"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ProtobufTaggedBase {
    public long[] tagsStack = new long[8];
    public int stackSize = -1;

    public final long getCurrentTagOrDefault() {
        int i2 = this.stackSize;
        if (i2 == -1) {
            return 19500L;
        }
        return this.tagsStack[i2];
    }

    public final long popTag() {
        int i2 = this.stackSize;
        if (i2 < 0) {
            throw new SerializationException("No tag in stack for requested element");
        }
        long[] jArr = this.tagsStack;
        this.stackSize = i2 - 1;
        return jArr[i2];
    }

    public final long popTagOrDefault() {
        int i2 = this.stackSize;
        if (i2 == -1) {
            return 19500L;
        }
        long[] jArr = this.tagsStack;
        this.stackSize = i2 - 1;
        return jArr[i2];
    }

    public final void pushTag(long j2) {
        if (j2 == 19500) {
            return;
        }
        int i2 = this.stackSize + 1;
        this.stackSize = i2;
        long[] jArr = this.tagsStack;
        if (i2 >= jArr.length) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
            this.tagsStack = jArrCopyOf;
        }
        this.tagsStack[i2] = j2;
    }
}
