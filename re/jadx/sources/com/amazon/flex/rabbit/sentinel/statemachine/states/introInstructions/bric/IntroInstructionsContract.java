package com.amazon.flex.rabbit.sentinel.statemachine.states.introInstructions.bric;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IntroInstructionsContract.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/introInstructions/bric/IntroInstructionsContract;", "", "instructionTitleText", "", "instructionBodyText", "instructionButtonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getInstructionTitleText", "()Ljava/lang/String;", "getInstructionBodyText", "getInstructionButtonText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IntroInstructionsContract {
    public static final int $stable = 0;
    private final String instructionBodyText;
    private final String instructionButtonText;
    private final String instructionTitleText;

    public IntroInstructionsContract() {
        this(null, null, null, 7, null);
    }

    public IntroInstructionsContract(String instructionTitleText, String instructionBodyText, String instructionButtonText) {
        Intrinsics.checkNotNullParameter(instructionTitleText, "instructionTitleText");
        Intrinsics.checkNotNullParameter(instructionBodyText, "instructionBodyText");
        Intrinsics.checkNotNullParameter(instructionButtonText, "instructionButtonText");
        this.instructionTitleText = instructionTitleText;
        this.instructionBodyText = instructionBodyText;
        this.instructionButtonText = instructionButtonText;
    }

    public /* synthetic */ IntroInstructionsContract(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "Identity Check" : str, (i2 & 2) != 0 ? "To verify your identity you’ll be asked to follow on-screen instructions.\n\nDo not drive during this check.\n\nData and images captured during this check will not be shared with customers." : str2, (i2 & 4) != 0 ? "Begin" : str3);
    }

    public static /* synthetic */ IntroInstructionsContract copy$default(IntroInstructionsContract introInstructionsContract, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = introInstructionsContract.instructionTitleText;
        }
        if ((i2 & 2) != 0) {
            str2 = introInstructionsContract.instructionBodyText;
        }
        if ((i2 & 4) != 0) {
            str3 = introInstructionsContract.instructionButtonText;
        }
        return introInstructionsContract.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInstructionTitleText() {
        return this.instructionTitleText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInstructionBodyText() {
        return this.instructionBodyText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInstructionButtonText() {
        return this.instructionButtonText;
    }

    public final IntroInstructionsContract copy(String instructionTitleText, String instructionBodyText, String instructionButtonText) {
        Intrinsics.checkNotNullParameter(instructionTitleText, "instructionTitleText");
        Intrinsics.checkNotNullParameter(instructionBodyText, "instructionBodyText");
        Intrinsics.checkNotNullParameter(instructionButtonText, "instructionButtonText");
        return new IntroInstructionsContract(instructionTitleText, instructionBodyText, instructionButtonText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IntroInstructionsContract)) {
            return false;
        }
        IntroInstructionsContract introInstructionsContract = (IntroInstructionsContract) other;
        return Intrinsics.areEqual(this.instructionTitleText, introInstructionsContract.instructionTitleText) && Intrinsics.areEqual(this.instructionBodyText, introInstructionsContract.instructionBodyText) && Intrinsics.areEqual(this.instructionButtonText, introInstructionsContract.instructionButtonText);
    }

    public final String getInstructionBodyText() {
        return this.instructionBodyText;
    }

    public final String getInstructionButtonText() {
        return this.instructionButtonText;
    }

    public final String getInstructionTitleText() {
        return this.instructionTitleText;
    }

    public int hashCode() {
        return this.instructionButtonText.hashCode() + c$$ExternalSyntheticOutline0.m(this.instructionTitleText.hashCode() * 31, 31, this.instructionBodyText);
    }

    public String toString() {
        String str = this.instructionTitleText;
        String str2 = this.instructionBodyText;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("IntroInstructionsContract(instructionTitleText=", str, ", instructionBodyText=", str2, ", instructionButtonText="), this.instructionButtonText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
