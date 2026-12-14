package com.amazon.rabbit.android.shared.deliveryinstructionfeedback;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeliveryInstructionFeedbackData.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/shared/deliveryinstructionfeedback/DeliveryInstructionFeedbackData;", "", "loopAttributes", "Lcom/amazon/rabbit/android/shared/deliveryinstructionfeedback/LoopAttributes;", "loopSpecificData", "Lcom/amazon/rabbit/android/shared/deliveryinstructionfeedback/LoopSpecificData;", "<init>", "(Lcom/amazon/rabbit/android/shared/deliveryinstructionfeedback/LoopAttributes;Lcom/amazon/rabbit/android/shared/deliveryinstructionfeedback/LoopSpecificData;)V", "getLoopAttributes", "()Lcom/amazon/rabbit/android/shared/deliveryinstructionfeedback/LoopAttributes;", "getLoopSpecificData", "()Lcom/amazon/rabbit/android/shared/deliveryinstructionfeedback/LoopSpecificData;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class DeliveryInstructionFeedbackData {
    public static final int $stable = 8;
    private final LoopAttributes loopAttributes;
    private final LoopSpecificData loopSpecificData;

    public DeliveryInstructionFeedbackData(LoopAttributes loopAttributes, LoopSpecificData loopSpecificData) {
        this.loopAttributes = loopAttributes;
        this.loopSpecificData = loopSpecificData;
    }

    public final LoopAttributes getLoopAttributes() {
        return this.loopAttributes;
    }

    public final LoopSpecificData getLoopSpecificData() {
        return this.loopSpecificData;
    }
}
