package kotlinx.datetime.internal.format;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.format.OffsetFields$sign$1;

/* JADX INFO: compiled from: FieldSpec.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class UnsignedFieldSpec<Target> extends AbstractFieldSpec<Target, Integer> {
    public final PropertyAccessor accessor;
    public final Integer defaultValue;
    public final int maxDigits;
    public final int maxValue;
    public final int minValue;
    public final String name;
    public final FieldSign<Target> sign;

    public UnsignedFieldSpec(PropertyAccessor accessor, int i2, int i3, OffsetFields$sign$1 offsetFields$sign$1, int i4) {
        int i5;
        String name = accessor.property.getName();
        Integer num = (i4 & 16) != 0 ? null : 0;
        offsetFields$sign$1 = (i4 & 32) != 0 ? null : offsetFields$sign$1;
        Intrinsics.checkNotNullParameter(accessor, "accessor");
        Intrinsics.checkNotNullParameter(name, "name");
        this.accessor = accessor;
        this.minValue = i2;
        this.maxValue = i3;
        this.name = name;
        this.defaultValue = num;
        this.sign = offsetFields$sign$1;
        if (i3 < 10) {
            i5 = 1;
        } else if (i3 < 100) {
            i5 = 2;
        } else {
            if (i3 >= 1000) {
                throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i3, "Max value ", " is too large"));
            }
            i5 = 3;
        }
        this.maxDigits = i5;
    }

    @Override // kotlinx.datetime.internal.format.FieldSpec
    public final Accessor<Target, Integer> getAccessor() {
        return this.accessor;
    }

    @Override // kotlinx.datetime.internal.format.FieldSpec
    public final Object getDefaultValue() {
        return this.defaultValue;
    }

    @Override // kotlinx.datetime.internal.format.FieldSpec
    public final String getName() {
        return this.name;
    }

    @Override // kotlinx.datetime.internal.format.FieldSpec
    public final FieldSign<Target> getSign() {
        return this.sign;
    }
}
