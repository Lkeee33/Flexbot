package kotlinx.datetime.internal.format.parser;

import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.MathKt;

/* JADX INFO: compiled from: NumberConsumer.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ReducedIntConsumer<Receiver> extends NumberConsumer<Receiver> {
    public final int baseFloor;
    public final int baseMod;
    public final int length;
    public final int modulo;
    public final AssignableField<Receiver, Integer> setter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReducedIntConsumer(int i2, int i3, AssignableField setter, String name) {
        super(Integer.valueOf(i2), name);
        Intrinsics.checkNotNullParameter(setter, "setter");
        Intrinsics.checkNotNullParameter(name, "name");
        this.length = i2;
        this.setter = setter;
        int i4 = MathKt.getPOWERS_OF_TEN()[i2];
        this.modulo = i4;
        int i5 = i3 % i4;
        this.baseMod = i5;
        this.baseFloor = i3 - i5;
        if (1 > i2 || i2 >= 10) {
            throw new IllegalArgumentException(MAPAuthenticator$3$$ExternalSyntheticOutline0.m(i2, "Invalid length for field ", name, ": ").toString());
        }
    }

    @Override // kotlinx.datetime.internal.format.parser.NumberConsumer
    public final NumberConsumptionError consume(CharSequence input, int i2, int i3, Object obj) {
        Intrinsics.checkNotNullParameter(input, "input");
        int asciiInt = NumberConsumerKt.parseAsciiInt(input, i2, i3);
        int i4 = this.baseMod;
        int i5 = this.baseFloor;
        if (asciiInt < i4) {
            i5 += this.modulo;
        }
        return NumberConsumerKt.setWithoutReassigning(this.setter, obj, Integer.valueOf(i5 + asciiInt));
    }

    @Override // kotlinx.datetime.internal.format.parser.NumberConsumer
    public final Integer getLength() {
        return Integer.valueOf(this.length);
    }
}
