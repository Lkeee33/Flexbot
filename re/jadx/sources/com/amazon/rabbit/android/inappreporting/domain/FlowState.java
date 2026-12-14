package com.amazon.rabbit.android.inappreporting.domain;

import a.B$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import androidx.compose.runtime.CompositionImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MissingCartFlow.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J=\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000fR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/domain/FlowState;", "", "transcript", "", "Lcom/amazon/rabbit/android/inappreporting/domain/TranscriptItem;", "options", "Lcom/amazon/rabbit/android/inappreporting/domain/OptionItem;", "isSubmitting", "", "isFinished", "<init>", "(Ljava/util/List;Ljava/util/List;ZZ)V", "getTranscript", "()Ljava/util/List;", "getOptions", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidInAppReporting-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FlowState {
    private final boolean isFinished;
    private final boolean isSubmitting;
    private final List<OptionItem> options;
    private final List<TranscriptItem> transcript;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowState(List<? extends TranscriptItem> transcript, List<OptionItem> options, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(transcript, "transcript");
        Intrinsics.checkNotNullParameter(options, "options");
        this.transcript = transcript;
        this.options = options;
        this.isSubmitting = z2;
        this.isFinished = z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlowState copy$default(FlowState flowState, List list, List list2, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = flowState.transcript;
        }
        if ((i2 & 2) != 0) {
            list2 = flowState.options;
        }
        if ((i2 & 4) != 0) {
            z2 = flowState.isSubmitting;
        }
        if ((i2 & 8) != 0) {
            z3 = flowState.isFinished;
        }
        return flowState.copy(list, list2, z2, z3);
    }

    public final List<TranscriptItem> component1() {
        return this.transcript;
    }

    public final List<OptionItem> component2() {
        return this.options;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSubmitting() {
        return this.isSubmitting;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsFinished() {
        return this.isFinished;
    }

    public final FlowState copy(List<? extends TranscriptItem> transcript, List<OptionItem> options, boolean isSubmitting, boolean isFinished) {
        Intrinsics.checkNotNullParameter(transcript, "transcript");
        Intrinsics.checkNotNullParameter(options, "options");
        return new FlowState(transcript, options, isSubmitting, isFinished);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlowState)) {
            return false;
        }
        FlowState flowState = (FlowState) other;
        return Intrinsics.areEqual(this.transcript, flowState.transcript) && Intrinsics.areEqual(this.options, flowState.options) && this.isSubmitting == flowState.isSubmitting && this.isFinished == flowState.isFinished;
    }

    public final List<OptionItem> getOptions() {
        return this.options;
    }

    public final List<TranscriptItem> getTranscript() {
        return this.transcript;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isFinished) + J$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(this.transcript.hashCode() * 31, 31, this.options), 31, this.isSubmitting);
    }

    public final boolean isFinished() {
        return this.isFinished;
    }

    public final boolean isSubmitting() {
        return this.isSubmitting;
    }

    public String toString() {
        List<TranscriptItem> list = this.transcript;
        List<OptionItem> list2 = this.options;
        return AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m(CompositionImpl$$ExternalSyntheticOutline0.m("FlowState(transcript=", ", options=", ", isSubmitting=", list, list2), this.isSubmitting, ", isFinished=", this.isFinished, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
