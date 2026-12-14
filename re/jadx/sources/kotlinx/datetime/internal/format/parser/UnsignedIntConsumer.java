package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: NumberConsumer.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class UnsignedIntConsumer<Receiver> extends NumberConsumer<Receiver> {
    public final Integer maxLength;
    public final Integer minLength;
    public final boolean multiplyByMinus1;
    public final AssignableField<Receiver, Integer> setter;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public UnsignedIntConsumer(Integer num, Integer num2, AssignableField<? super Receiver, Integer> setter, String name, boolean z2) {
        Intrinsics.checkNotNullParameter(setter, "setter");
        Intrinsics.checkNotNullParameter(name, "name");
        Integer num3 = Intrinsics.areEqual(num, num2) ? num : null;
        super(num3, name);
        this.minLength = num;
        this.maxLength = num2;
        this.setter = setter;
        this.multiplyByMinus1 = z2;
        if (num3 == null || new IntRange(1, 9, 1).contains(num3.intValue())) {
            return;
        }
        throw new IllegalArgumentException(("Invalid length for field " + name + ": " + num3).toString());
    }

    @Override // kotlinx.datetime.internal.format.parser.NumberConsumer
    public final NumberConsumptionError consume(CharSequence input, int i2, int i3, Object obj) {
        Intrinsics.checkNotNullParameter(input, "input");
        Integer num = this.maxLength;
        if (num != null && i3 - i2 > num.intValue()) {
            return new NumberConsumptionError.TooManyDigits(num.intValue());
        }
        Integer num2 = this.minLength;
        if (num2 != null && i3 - i2 < num2.intValue()) {
            return new NumberConsumptionError.TooFewDigits(num2.intValue());
        }
        Integer asciiIntOrNull = NumberConsumerKt.parseAsciiIntOrNull(input, i2, i3);
        if (asciiIntOrNull == null) {
            return NumberConsumptionError.ExpectedInt.INSTANCE;
        }
        boolean z2 = this.multiplyByMinus1;
        int iIntValue = asciiIntOrNull.intValue();
        if (z2) {
            iIntValue = -iIntValue;
        }
        return NumberConsumerKt.setWithoutReassigning(this.setter, obj, Integer.valueOf(iIntValue));
    }
}
