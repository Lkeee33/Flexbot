package kotlin.reflect.jvm.internal.impl.km.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: FlagDelegatesImpl.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class BooleanFlagDelegate<Node> {
    public final FlagImpl flag;
    public final KMutableProperty1<Node, Integer> flags;
    public final int mask;

    public BooleanFlagDelegate(KMutableProperty1<Node, Integer> flags, FlagImpl flag) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(flag, "flag");
        this.flags = flags;
        this.flag = flag;
        if (flag.getBitWidth$kotlin_metadata() == 1 && flag.getValue$kotlin_metadata() == 1) {
            this.mask = 1 << flag.getOffset$kotlin_metadata();
            return;
        }
        throw new IllegalArgumentException(("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but " + flag + " was passed").toString());
    }

    public final boolean getValue(Node node, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.flag.invoke(this.flags.get(node).intValue());
    }

    public final void setValue(Node node, KProperty<?> property, boolean z2) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(property, "property");
        int i2 = this.mask;
        KMutableProperty1<Node, Integer> kMutableProperty1 = this.flags;
        if (z2) {
            iIntValue = i2 | kMutableProperty1.get(node).intValue();
        } else {
            iIntValue = (~i2) & kMutableProperty1.get(node).intValue();
        }
        kMutableProperty1.set(node, Integer.valueOf(iIntValue));
    }
}
