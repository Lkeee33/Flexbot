package com.amazon.rabbit.android.shared.intrinsics;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: ApplyOperatorTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u000b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\bJ\u001d\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\bJ\u001d\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\bJ\u001d\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\b¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/shared/intrinsics/ApplyDoubleOperator;", "Lcom/amazon/rabbit/android/shared/intrinsics/ApplyOperatorTask;", "", "<init>", "()V", "add", "value1", "value2", "(DD)Ljava/lang/Double;", "subtract", "multiply", "divide", "mod", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ApplyDoubleOperator extends ApplyOperatorTask<Double> {
    public static final int $stable = 0;

    public Double add(double value1, double value2) {
        return Double.valueOf(value1 + value2);
    }

    @Override // com.amazon.rabbit.android.shared.intrinsics.ApplyOperatorTask
    public /* bridge */ /* synthetic */ Double add(Double d2, Double d3) {
        return add(d2.doubleValue(), d3.doubleValue());
    }

    public Double divide(double value1, double value2) {
        return Double.valueOf(value1 / value2);
    }

    @Override // com.amazon.rabbit.android.shared.intrinsics.ApplyOperatorTask
    public /* bridge */ /* synthetic */ Double divide(Double d2, Double d3) {
        return divide(d2.doubleValue(), d3.doubleValue());
    }

    public Double mod(double value1, double value2) {
        return Double.valueOf(value1 % value2);
    }

    @Override // com.amazon.rabbit.android.shared.intrinsics.ApplyOperatorTask
    public /* bridge */ /* synthetic */ Double mod(Double d2, Double d3) {
        return mod(d2.doubleValue(), d3.doubleValue());
    }

    public Double multiply(double value1, double value2) {
        return Double.valueOf(value1 * value2);
    }

    @Override // com.amazon.rabbit.android.shared.intrinsics.ApplyOperatorTask
    public /* bridge */ /* synthetic */ Double multiply(Double d2, Double d3) {
        return multiply(d2.doubleValue(), d3.doubleValue());
    }

    public Double subtract(double value1, double value2) {
        return Double.valueOf(value1 - value2);
    }

    @Override // com.amazon.rabbit.android.shared.intrinsics.ApplyOperatorTask
    public /* bridge */ /* synthetic */ Double subtract(Double d2, Double d3) {
        return subtract(d2.doubleValue(), d3.doubleValue());
    }
}
