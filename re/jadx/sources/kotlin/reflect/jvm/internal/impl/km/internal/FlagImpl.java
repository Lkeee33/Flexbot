package kotlin.reflect.jvm.internal.impl.km.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;

/* JADX INFO: compiled from: FlagImpl.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class FlagImpl {
    public final int bitWidth;
    public final int offset;
    public final int value;

    public FlagImpl(int i2, int i3, int i4) {
        this.offset = i2;
        this.bitWidth = i3;
        this.value = i4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlagImpl(Flags.BooleanFlagField field) {
        this(field, 1);
        Intrinsics.checkNotNullParameter(field, "field");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlagImpl(Flags.FlagField<?> field, int i2) {
        this(field.offset, field.bitWidth, i2);
        Intrinsics.checkNotNullParameter(field, "field");
    }

    public final int getBitWidth$kotlin_metadata() {
        return this.bitWidth;
    }

    public final int getOffset$kotlin_metadata() {
        return this.offset;
    }

    public final int getValue$kotlin_metadata() {
        return this.value;
    }

    public final boolean invoke(int i2) {
        return ((i2 >>> this.offset) & ((1 << this.bitWidth) - 1)) == this.value;
    }

    public final int plus$kotlin_metadata(int i2) {
        int i3 = (1 << this.bitWidth) - 1;
        int i4 = this.offset;
        return (i2 & (~(i3 << i4))) + (this.value << i4);
    }
}
