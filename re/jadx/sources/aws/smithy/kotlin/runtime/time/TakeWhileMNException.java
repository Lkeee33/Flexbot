package aws.smithy.kotlin.runtime.time;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParserCombinators.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class TakeWhileMNException extends ParseException {
    public final int expected;
    public final int matched;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakeWhileMNException(String input, int i2, int i3, int i4) {
        super(input, "expected at least " + i3 + " matches of predicate; only matched " + i4, i2);
        Intrinsics.checkNotNullParameter(input, "input");
        this.expected = i3;
        this.matched = i4;
    }
}
