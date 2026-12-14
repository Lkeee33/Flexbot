package com.amazon.feedback.utils.input;

import com.amazon.rabbit.android.communication.iris.models.FeedbackOption;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoopBoxWithListAccessCodeInput.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012.\u0010\u0005\u001a*\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006j\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b`\t¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\u0011J6\u0010\u0012\u001a*\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006j\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b`\tHÀ\u0003¢\u0006\u0002\b\u0013JK\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u000320\b\u0002\u0010\u0005\u001a*\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006j\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b`\tHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0007HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR<\u0010\u0005\u001a*\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006j\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b`\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/feedback/utils/input/LoopAccessCodeOptionsAndOptionDisableLists;", "", "options", "", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackOption;", "optionDisableMap", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "<init>", "(Ljava/util/List;Ljava/util/HashMap;)V", "getOptions$RabbitDeliveryInstructionFeedbackIngress_Kotlin_release", "()Ljava/util/List;", "getOptionDisableMap$RabbitDeliveryInstructionFeedbackIngress_Kotlin_release", "()Ljava/util/HashMap;", "component1", "component1$RabbitDeliveryInstructionFeedbackIngress_Kotlin_release", "component2", "component2$RabbitDeliveryInstructionFeedbackIngress_Kotlin_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDeliveryInstructionFeedbackIngress-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LoopAccessCodeOptionsAndOptionDisableLists {
    private final HashMap<String, List<String>> optionDisableMap;
    private final List<FeedbackOption> options;

    public LoopAccessCodeOptionsAndOptionDisableLists(List<FeedbackOption> options, HashMap<String, List<String>> optionDisableMap) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(optionDisableMap, "optionDisableMap");
        this.options = options;
        this.optionDisableMap = optionDisableMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LoopAccessCodeOptionsAndOptionDisableLists copy$default(LoopAccessCodeOptionsAndOptionDisableLists loopAccessCodeOptionsAndOptionDisableLists, List list, HashMap map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = loopAccessCodeOptionsAndOptionDisableLists.options;
        }
        if ((i2 & 2) != 0) {
            map = loopAccessCodeOptionsAndOptionDisableLists.optionDisableMap;
        }
        return loopAccessCodeOptionsAndOptionDisableLists.copy(list, map);
    }

    public final List<FeedbackOption> component1$RabbitDeliveryInstructionFeedbackIngress_Kotlin_release() {
        return this.options;
    }

    public final HashMap<String, List<String>> component2$RabbitDeliveryInstructionFeedbackIngress_Kotlin_release() {
        return this.optionDisableMap;
    }

    public final LoopAccessCodeOptionsAndOptionDisableLists copy(List<FeedbackOption> options, HashMap<String, List<String>> optionDisableMap) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(optionDisableMap, "optionDisableMap");
        return new LoopAccessCodeOptionsAndOptionDisableLists(options, optionDisableMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoopAccessCodeOptionsAndOptionDisableLists)) {
            return false;
        }
        LoopAccessCodeOptionsAndOptionDisableLists loopAccessCodeOptionsAndOptionDisableLists = (LoopAccessCodeOptionsAndOptionDisableLists) other;
        return Intrinsics.areEqual(this.options, loopAccessCodeOptionsAndOptionDisableLists.options) && Intrinsics.areEqual(this.optionDisableMap, loopAccessCodeOptionsAndOptionDisableLists.optionDisableMap);
    }

    public final HashMap<String, List<String>> getOptionDisableMap$RabbitDeliveryInstructionFeedbackIngress_Kotlin_release() {
        return this.optionDisableMap;
    }

    public final List<FeedbackOption> getOptions$RabbitDeliveryInstructionFeedbackIngress_Kotlin_release() {
        return this.options;
    }

    public int hashCode() {
        return this.optionDisableMap.hashCode() + (this.options.hashCode() * 31);
    }

    public String toString() {
        return "LoopAccessCodeOptionsAndOptionDisableLists(options=" + this.options + ", optionDisableMap=" + this.optionDisableMap + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
