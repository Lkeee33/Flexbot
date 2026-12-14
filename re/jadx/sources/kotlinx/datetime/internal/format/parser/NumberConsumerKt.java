package kotlinx.datetime.internal.format.parser;

import kotlinx.datetime.internal.UtilKt;

/* JADX INFO: compiled from: NumberConsumer.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class NumberConsumerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int parseAsciiInt(CharSequence charSequence, int i2, int i3) {
        int iAsciiDigitToInt = 0;
        while (i2 < i3) {
            iAsciiDigitToInt = (iAsciiDigitToInt * 10) + UtilKt.asciiDigitToInt(charSequence.charAt(i2));
            i2++;
        }
        return iAsciiDigitToInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer parseAsciiIntOrNull(CharSequence charSequence, int i2, int i3) {
        int iAsciiDigitToInt = 0;
        while (i2 < i3) {
            iAsciiDigitToInt = (iAsciiDigitToInt * 10) + UtilKt.asciiDigitToInt(charSequence.charAt(i2));
            if (iAsciiDigitToInt < 0) {
                return null;
            }
            i2++;
        }
        return Integer.valueOf(iAsciiDigitToInt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <Object, Type> NumberConsumptionError setWithoutReassigning(AssignableField<? super Object, Type> assignableField, Object object, Type type) {
        Type typeTrySetWithoutReassigning = assignableField.trySetWithoutReassigning(object, type);
        if (typeTrySetWithoutReassigning == null) {
            return null;
        }
        return new NumberConsumptionError.Conflicting(typeTrySetWithoutReassigning);
    }
}
