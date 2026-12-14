package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NumberConsumer.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ConstantNumberConsumer<Receiver> extends NumberConsumer<Receiver> {
    public final String expected;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstantNumberConsumer(String expected) {
        super(Integer.valueOf(expected.length()), "the predefined string ".concat(expected));
        Intrinsics.checkNotNullParameter(expected, "expected");
        this.expected = expected;
    }

    @Override // kotlinx.datetime.internal.format.parser.NumberConsumer
    public final NumberConsumptionError consume(CharSequence input, int i2, int i3, Object obj) {
        Intrinsics.checkNotNullParameter(input, "input");
        String string = input.subSequence(i2, i3).toString();
        String str = this.expected;
        if (Intrinsics.areEqual(string, str)) {
            return null;
        }
        return new NumberConsumptionError.WrongConstant(str);
    }
}
