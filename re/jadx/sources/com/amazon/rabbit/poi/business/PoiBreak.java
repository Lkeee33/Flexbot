package com.amazon.rabbit.poi.business;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.Instruction;
import com.amazon.rabbit.instruction.client.kotlin.TakeBreakEventData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiBreak.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/poi/business/PoiBreak;", "", "instruction", "Lcom/amazon/rabbit/instruction/client/kotlin/Instruction;", "breakType", "Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreakEventData$BreakType;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/Instruction;Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreakEventData$BreakType;)V", "getInstruction", "()Lcom/amazon/rabbit/instruction/client/kotlin/Instruction;", "getBreakType", "()Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreakEventData$BreakType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PoiBreak {
    private final TakeBreakEventData.BreakType breakType;
    private final Instruction instruction;

    public PoiBreak(Instruction instruction, TakeBreakEventData.BreakType breakType) {
        Intrinsics.checkNotNullParameter(instruction, "instruction");
        Intrinsics.checkNotNullParameter(breakType, "breakType");
        this.instruction = instruction;
        this.breakType = breakType;
    }

    public static /* synthetic */ PoiBreak copy$default(PoiBreak poiBreak, Instruction instruction, TakeBreakEventData.BreakType breakType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            instruction = poiBreak.instruction;
        }
        if ((i2 & 2) != 0) {
            breakType = poiBreak.breakType;
        }
        return poiBreak.copy(instruction, breakType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Instruction getInstruction() {
        return this.instruction;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TakeBreakEventData.BreakType getBreakType() {
        return this.breakType;
    }

    public final PoiBreak copy(Instruction instruction, TakeBreakEventData.BreakType breakType) {
        Intrinsics.checkNotNullParameter(instruction, "instruction");
        Intrinsics.checkNotNullParameter(breakType, "breakType");
        return new PoiBreak(instruction, breakType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PoiBreak)) {
            return false;
        }
        PoiBreak poiBreak = (PoiBreak) other;
        return Intrinsics.areEqual(this.instruction, poiBreak.instruction) && this.breakType == poiBreak.breakType;
    }

    public final TakeBreakEventData.BreakType getBreakType() {
        return this.breakType;
    }

    public final Instruction getInstruction() {
        return this.instruction;
    }

    public int hashCode() {
        return this.breakType.hashCode() + (this.instruction.hashCode() * 31);
    }

    public String toString() {
        return "PoiBreak(instruction=" + this.instruction + ", breakType=" + this.breakType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
