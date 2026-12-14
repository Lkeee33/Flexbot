package com.amazon.rabbit.android.shared.intrinsics;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: ApplyOperatorTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\bJ\u001d\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\bJ\u001d\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\bJ\u001d\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\b¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/shared/intrinsics/ApplyIntOperator;", "Lcom/amazon/rabbit/android/shared/intrinsics/ApplyOperatorTask;", "", "<init>", "()V", "add", "value1", "value2", "(II)Ljava/lang/Integer;", "subtract", "multiply", "divide", "mod", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ApplyIntOperator extends ApplyOperatorTask<Integer> {
    public static final int $stable = 0;

    public Integer add(int value1, int value2) {
        return Integer.valueOf(value1 + value2);
    }

    @Override // com.amazon.rabbit.android.shared.intrinsics.ApplyOperatorTask
    public /* bridge */ /* synthetic */ Integer add(Integer num, Integer num2) {
        return add(num.intValue(), num2.intValue());
    }

    public Integer divide(int value1, int value2) {
        return Integer.valueOf(value1 / value2);
    }

    @Override // com.amazon.rabbit.android.shared.intrinsics.ApplyOperatorTask
    public /* bridge */ /* synthetic */ Integer divide(Integer num, Integer num2) {
        return divide(num.intValue(), num2.intValue());
    }

    public Integer mod(int value1, int value2) {
        return Integer.valueOf(value1 % value2);
    }

    @Override // com.amazon.rabbit.android.shared.intrinsics.ApplyOperatorTask
    public /* bridge */ /* synthetic */ Integer mod(Integer num, Integer num2) {
        return mod(num.intValue(), num2.intValue());
    }

    public Integer multiply(int value1, int value2) {
        return Integer.valueOf(value1 * value2);
    }

    @Override // com.amazon.rabbit.android.shared.intrinsics.ApplyOperatorTask
    public /* bridge */ /* synthetic */ Integer multiply(Integer num, Integer num2) {
        return multiply(num.intValue(), num2.intValue());
    }

    public Integer subtract(int value1, int value2) {
        return Integer.valueOf(value1 - value2);
    }

    @Override // com.amazon.rabbit.android.shared.intrinsics.ApplyOperatorTask
    public /* bridge */ /* synthetic */ Integer subtract(Integer num, Integer num2) {
        return subtract(num.intValue(), num2.intValue());
    }
}
