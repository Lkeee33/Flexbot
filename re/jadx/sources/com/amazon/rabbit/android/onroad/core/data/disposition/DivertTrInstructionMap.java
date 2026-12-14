package com.amazon.rabbit.android.onroad.core.data.disposition;

import com.amazon.rabbit.android.data.ptrs.model.TRInstruction;
import com.amazon.rabbit.android.texttranslation.data.analytics.TextTranslationClientMetrics;
import java.util.Collection;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DivertTrInstructionMap.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/data/disposition/DivertTrInstructionMap;", "", "<init>", "()V", "getInstructions", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TRInstruction;", TextTranslationClientMetrics.NOTE_DISPLAY_TYPE_ORIGINAL, "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DivertTrInstructionMap {
    public static final DivertTrInstructionMap INSTANCE = new DivertTrInstructionMap();

    private DivertTrInstructionMap() {
    }

    @JvmStatic
    public static final Set<TRInstruction> getInstructions(Set<? extends TRInstruction> original) {
        Intrinsics.checkNotNullParameter(original, "original");
        Set<? extends TRInstruction> set = original;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            for (TRInstruction tRInstruction : set) {
                if (tRInstruction == TRInstruction.DELIVER_TO_LOCKER || tRInstruction == TRInstruction.DELIVER_TO_SHARED_DELIVERY_PLACE) {
                    return SetsKt__SetsKt.emptySet();
                }
            }
        }
        return SetsKt__SetsJVMKt.setOf(TRInstruction.DELIVER_TO_LOCKER);
    }
}
