package com.amazon.rabbit.unifiedpickups.tasks;

import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NumberInstructionsTask.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0004HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/tasks/NumberInstructionsContract;", "", "instructionSets", "", "", "footerMessage", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getInstructionSets", "()Ljava/util/List;", "getFooterMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NumberInstructionsContract {
    private final String footerMessage;
    private final List<List<String>> instructionSets;

    /* JADX WARN: Multi-variable type inference failed */
    public NumberInstructionsContract(List<? extends List<String>> instructionSets, String footerMessage) {
        Intrinsics.checkNotNullParameter(instructionSets, "instructionSets");
        Intrinsics.checkNotNullParameter(footerMessage, "footerMessage");
        this.instructionSets = instructionSets;
        this.footerMessage = footerMessage;
    }

    public /* synthetic */ NumberInstructionsContract(List list, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? "" : str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NumberInstructionsContract copy$default(NumberInstructionsContract numberInstructionsContract, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = numberInstructionsContract.instructionSets;
        }
        if ((i2 & 2) != 0) {
            str = numberInstructionsContract.footerMessage;
        }
        return numberInstructionsContract.copy(list, str);
    }

    public final List<List<String>> component1() {
        return this.instructionSets;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFooterMessage() {
        return this.footerMessage;
    }

    public final NumberInstructionsContract copy(List<? extends List<String>> instructionSets, String footerMessage) {
        Intrinsics.checkNotNullParameter(instructionSets, "instructionSets");
        Intrinsics.checkNotNullParameter(footerMessage, "footerMessage");
        return new NumberInstructionsContract(instructionSets, footerMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NumberInstructionsContract)) {
            return false;
        }
        NumberInstructionsContract numberInstructionsContract = (NumberInstructionsContract) other;
        return Intrinsics.areEqual(this.instructionSets, numberInstructionsContract.instructionSets) && Intrinsics.areEqual(this.footerMessage, numberInstructionsContract.footerMessage);
    }

    public final String getFooterMessage() {
        return this.footerMessage;
    }

    public final List<List<String>> getInstructionSets() {
        return this.instructionSets;
    }

    public int hashCode() {
        return this.footerMessage.hashCode() + (this.instructionSets.hashCode() * 31);
    }

    public String toString() {
        return Fragment$$ExternalSyntheticOutline0.m("NumberInstructionsContract(instructionSets=", ", footerMessage=", this.footerMessage, CrashDetailKeys.CLOSED_PARENTHESIS, this.instructionSets);
    }
}
