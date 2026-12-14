package com.amazon.rabbit.android.thirdpartylockers.presentation.slotaccess;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SlotAccessContract.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/InstructionStep;", "", "text", "", "decoration", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/StepDecoration;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/StepDecoration;)V", "getText", "()Ljava/lang/String;", "getDecoration", "()Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/StepDecoration;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InstructionStep {
    private final StepDecoration decoration;
    private final String text;

    public InstructionStep(String text, StepDecoration decoration) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(decoration, "decoration");
        this.text = text;
        this.decoration = decoration;
    }

    public /* synthetic */ InstructionStep(String str, StepDecoration stepDecoration, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? StepDecoration.None.INSTANCE : stepDecoration);
    }

    public static /* synthetic */ InstructionStep copy$default(InstructionStep instructionStep, String str, StepDecoration stepDecoration, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = instructionStep.text;
        }
        if ((i2 & 2) != 0) {
            stepDecoration = instructionStep.decoration;
        }
        return instructionStep.copy(str, stepDecoration);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StepDecoration getDecoration() {
        return this.decoration;
    }

    public final InstructionStep copy(String text, StepDecoration decoration) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(decoration, "decoration");
        return new InstructionStep(text, decoration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstructionStep)) {
            return false;
        }
        InstructionStep instructionStep = (InstructionStep) other;
        return Intrinsics.areEqual(this.text, instructionStep.text) && Intrinsics.areEqual(this.decoration, instructionStep.decoration);
    }

    public final StepDecoration getDecoration() {
        return this.decoration;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return this.decoration.hashCode() + (this.text.hashCode() * 31);
    }

    public String toString() {
        return "InstructionStep(text=" + this.text + ", decoration=" + this.decoration + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
