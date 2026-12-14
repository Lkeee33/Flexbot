package com.amazon.rabbit.android.pod.util;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PhotoEligibilityResult.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/pod/util/PhotoEligibilityResult;", "", "isEligible", "", "isEligibleDueToAdaptiveGuardrails", "adaptiveGuardrailEvaluationDuration", "", "<init>", "(ZZJ)V", "()Z", "getAdaptiveGuardrailEvaluationDuration", "()J", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoEligibilityResult {
    private final long adaptiveGuardrailEvaluationDuration;
    private final boolean isEligible;
    private final boolean isEligibleDueToAdaptiveGuardrails;

    public PhotoEligibilityResult(boolean z2, boolean z3, long j2) {
        this.isEligible = z2;
        this.isEligibleDueToAdaptiveGuardrails = z3;
        this.adaptiveGuardrailEvaluationDuration = j2;
    }

    public /* synthetic */ PhotoEligibilityResult(boolean z2, boolean z3, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, (i2 & 2) != 0 ? false : z3, (i2 & 4) != 0 ? 0L : j2);
    }

    public final long getAdaptiveGuardrailEvaluationDuration() {
        return this.adaptiveGuardrailEvaluationDuration;
    }

    /* JADX INFO: renamed from: isEligible, reason: from getter */
    public final boolean getIsEligible() {
        return this.isEligible;
    }

    /* JADX INFO: renamed from: isEligibleDueToAdaptiveGuardrails, reason: from getter */
    public final boolean getIsEligibleDueToAdaptiveGuardrails() {
        return this.isEligibleDueToAdaptiveGuardrails;
    }
}
